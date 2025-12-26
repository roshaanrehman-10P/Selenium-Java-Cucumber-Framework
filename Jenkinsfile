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
    mail(
      to: 'roshaan.rehman@gmail.com',
      subject: "Jenkins test mail",
      body: "Pipeline executed. Build URL: ${env.BUILD_URL}"
    )
  }
}
}
