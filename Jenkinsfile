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
        // Windows Jenkins? replace 'sh' with 'bat'
        sh 'mvn -B -U clean test'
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
      emailext(
        to: 'your_recipients@company.com',
        subject: "[${currentBuild.currentResult}] Automation - ${env.JOB_NAME} #${env.BUILD_NUMBER}",
        body: """<p>Status: <b>${currentBuild.currentResult}</b></p>
                 <p>Build: <a href="${env.BUILD_URL}">${env.BUILD_URL}</a></p>""",
        attachLog: true
      )
    }
  }
}
