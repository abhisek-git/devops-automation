pipeline {
    agent any
    tools {
        maven 'Maven-3.9.5'
    }
    environment {
        PATH = "/bin:/usr/bin:/usr/local/bin:${env.PATH}"
    }
    stages {
        stage('Build Maven') {
            steps {
                checkout scmGit(
                    branches: [[name: '*/main']],
                    extensions: [],
                    userRemoteConfigs: [[url: 'https://github.com/abhisek-git/devops-automation']]
                )
                sh 'mvn clean install'
            }
        }
        stage('Build Docker Image') {
            steps {
                sh 'docker build -t abhi331/devops-automation .'
            }
        }
        stage('Push docker image to docker hub'){
            steps{
                withCredentials([string(credentialsId: 'dockerhub-pwd', variable: 'dockerhubpwd')]) {
                    sh 'docker login -u abhi331 -p ${dockerhubpwd}'
                }
                sh 'docker push abhi331/devops-automation'
            }
        }
    }
}
