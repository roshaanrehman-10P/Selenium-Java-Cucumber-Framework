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
      subject: "[${currentBuild.currentResult}] ${env.JOB_NAME} #${env.BUILD_NUMBER}",
      body: """
        <p><b>Status:</b> ${currentBuild.currentResult}</p>
        <p><b>Job:</b> ${env.JOB_NAME}</p>
        <p><b>Build:</b> <a href="${env.BUILD_URL}">${env.BUILD_URL}</a></p>
      """,
      mimeType: 'text/html'
    )
  }
}

}
