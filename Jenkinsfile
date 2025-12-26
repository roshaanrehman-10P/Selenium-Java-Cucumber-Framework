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

    stage('Publish JUnit') {
      steps {
        junit allowEmptyResults: true, testResults: '**/surefire-reports/*.xml'
      }
    }

    stage('Archive Artifacts') {
      steps {
        archiveArtifacts artifacts: '**/target/**', allowEmptyArchive: true
      }
    }
  }

  post {
  always {
    script {
      def result = currentBuild.currentResult
      def buildUrl = env.BUILD_URL
      def jobName = env.JOB_NAME
      def buildNumber = env.BUILD_NUMBER

      // Pull JUnit summary from Jenkins (works after junit step runs)
      def total = 0
      def failed = 0
      def skipped = 0
      try {
        def action = currentBuild.rawBuild.getAction(hudson.tasks.junit.TestResultAction)
        if (action != null) {
          total = action.totalCount
          failed = action.failCount
          skipped = action.skipCount
        }
      } catch (ignored) {
        // if junit plugin not present or no results, keep zeros
      }
      def passed = Math.max(total - failed - skipped, 0)

      def badge = (result == 'SUCCESS') ? '✅ PASSED' : (result == 'FAILURE') ? '❌ FAILED' : "⚠️ ${result}"
      def summaryColor = (result == 'SUCCESS') ? '#1a7f37' : (result == 'FAILURE') ? '#d1242f' : '#9a6700'

      def html = """
      <div style="font-family:Segoe UI, Arial, sans-serif; font-size:14px; color:#111;">
        <div style="padding:14px 16px; border-radius:10px; border:1px solid #e6e6e6;">
          <div style="display:flex; align-items:center; justify-content:space-between; gap:12px;">
            <div>
              <div style="font-size:16px; font-weight:600;">Daily Automation Report</div>
              <div style="color:#666;">${jobName} • Build #${buildNumber}</div>
            </div>
            <div style="padding:8px 12px; border-radius:999px; background:${summaryColor}; color:#fff; font-weight:600;">
              ${badge}
            </div>
          </div>

          <hr style="border:none; border-top:1px solid #eee; margin:14px 0;" />

          <table style="width:100%; border-collapse:collapse;">
            <tr>
              <td style="padding:8px 0; color:#666; width:160px;">Build Link</td>
              <td style="padding:8px 0;"><a href="${buildUrl}" style="color:#0b57d0; text-decoration:none;">Open in Jenkins</a></td>
            </tr>
            <tr>
              <td style="padding:8px 0; color:#666;">Test Summary</td>
              <td style="padding:8px 0;">
                <span style="display:inline-block; padding:6px 10px; border-radius:8px; background:#f6f8fa; border:1px solid #e6e6e6; margin-right:8px;">
                  Total: <b>${total}</b>
                </span>
                <span style="display:inline-block; padding:6px 10px; border-radius:8px; background:#f6f8fa; border:1px solid #e6e6e6; margin-right:8px;">
                  Passed: <b>${passed}</b>
                </span>
                <span style="display:inline-block; padding:6px 10px; border-radius:8px; background:#fff5f5; border:1px solid #ffd6d6; margin-right:8px;">
                  Failed: <b>${failed}</b>
                </span>
                <span style="display:inline-block; padding:6px 10px; border-radius:8px; background:#fffaf0; border:1px solid #ffe3b3;">
                  Skipped: <b>${skipped}</b>
                </span>
              </td>
            </tr>
            <tr>
              <td style="padding:8px 0; color:#666;">Triggered By</td>
              <td style="padding:8px 0;">${currentBuild.rawBuild.getCause(hudson.model.Cause$UserIdCause)?.userName ?: 'Scheduler / SCM'}</td>
            </tr>
          </table>

          <hr style="border:none; border-top:1px solid #eee; margin:14px 0;" />

          <div style="color:#666; font-size:12px;">
            Sent by Jenkins • ${new Date().toString()}
          </div>
        </div>
      </div>
      """

      emailext(
        to: 'roshaan.rehman@gmail.com',
        subject: "[${result}] ${jobName} #${buildNumber} - Daily Automation",
        body: html,
        mimeType: 'text/html',
        attachLog: true
      )
    }
  }
}


}
