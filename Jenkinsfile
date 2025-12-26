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
    emailext(
      to: 'roshaan.rehman@gmail.com',
      subject: "Email-ext test - ${env.JOB_NAME} #${env.BUILD_NUMBER} (${currentBuild.currentResult})",
      body: "If you got this, email-ext works. Build: ${env.BUILD_URL}",
      mimeType: 'text/plain'
    )
  }
}

}
