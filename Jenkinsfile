pipeline {
  agent any
  tools {
    jdk 'JDK17'
    maven 'Maven3'
  }
  options {
    timestamps()
    disableConcurrentBuilds()
  }
  stages {
    stage('Checkout') {
      steps { checkout scm }
    }
    stage('Build & Test') {
      steps {
        bat 'mvn -B -U clean test'
      }
    }
    stage('Allure Report') {
      steps {
        catchError(buildResult: 'UNSTABLE', stageResult: 'UNSTABLE') {
          allure([
            jdk: '',
            commandline: 'allure',
            includeProperties: false,
            results: [[path: 'allure-results']]
          ])
        }
      }
    }
  }
  post {
    always {
      junit allowEmptyResults: true, testResults: '**/surefire-reports/*.xml'
      archiveArtifacts(
        artifacts: '**/surefire-reports/*.xml',
        allowEmptyArchive: true
      )
      script {
        def result = currentBuild.currentResult
        def buildUrl = env.BUILD_URL
        def jobName = env.JOB_NAME
        def buildNumber = env.BUILD_NUMBER
        def allureUrl = "${buildUrl}allure/"

        // ── Notify n8n Regression Agent ──────────────────────────────
        try {
          bat """
            curl -s -X POST "http://localhost:5678/webhook/jenkins-regression" ^
                 -H "Content-Type: application/json" ^
                 -d "{\\"jobName\\": \\"${jobName}\\", \\"buildNumber\\": ${buildNumber}, \\"buildUrl\\": \\"${buildUrl}\\", \\"buildResult\\": \\"${result}\\"}"
          """
        } catch (err) {
          echo "n8n webhook call failed (non-blocking): ${err.message}"
        }
        // ─────────────────────────────────────────────────────────────

        def badge = (result == 'SUCCESS')   ? '&#9989; PASSED'
                  : (result == 'FAILURE')   ? '&#10060; FAILED'
                  : (result == 'UNSTABLE')  ? '&#9888;&#65039; UNSTABLE'
                  : "&#9888;&#65039; ${result}"
        def color = (result == 'SUCCESS')   ? '#1a7f37'
                  : (result == 'FAILURE')   ? '#d1242f'
                  : (result == 'UNSTABLE')  ? '#9a6700'
                  : '#9a6700'
        def html = """
        <div style="font-family:Segoe UI, Arial, sans-serif; font-size:14px; color:#111;">
          <div style="max-width:720px; margin:0 auto; padding:16px; border-radius:12px; border:1px solid #e6e6e6;">
            <div style="display:flex; justify-content:space-between; align-items:center; gap:12px;">
              <div>
                <div style="font-size:16px; font-weight:700;">Daily Automation Report</div>
                <div style="color:#666;">${jobName} - Build #${buildNumber}</div>
              </div>
              <div style="padding:8px 12px; border-radius:999px; background:${color}; color:#fff; font-weight:700;">
                ${badge}
              </div>
            </div>
            <hr style="border:none; border-top:1px solid #eee; margin:14px 0;" />
            <div style="margin-bottom:12px;">
              <a href="${buildUrl}"
                 style="display:inline-block; padding:10px 14px; border-radius:10px; background:#f6f8fa; border:1px solid #e6e6e6;
                        text-decoration:none; color:#111; font-weight:600; margin-right:8px;">
                Open Build
              </a>
              <a href="${allureUrl}"
                 style="display:inline-block; padding:10px 14px; border-radius:10px; background:#0b57d0; border:1px solid #0b57d0;
                        text-decoration:none; color:#fff; font-weight:700;">
                View Allure Report
              </a>
            </div>
            <div style="color:#666; font-size:12px;">
              Sent by Jenkins - ${new Date().toString()}
            </div>
          </div>
        </div>
        """
        emailext(
          to: 'roshaan.rehman@gmail.com',
          subject: "[${result}] ${env.JOB_NAME} #${env.BUILD_NUMBER} - Automation Report",
          body: html,
          mimeType: 'text/html; charset=UTF-8',
          attachLog: true
        )
      }
    }
  }
}
