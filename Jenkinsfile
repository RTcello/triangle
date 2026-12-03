// ==================================================================
// TP2 - Pipeline Jenkins (5 etapes de l'enonce)
//
//  1. git checkout
//  2. Compile                     (mvn compile)
//  3. Unit Test Execution         (mvn test)
//  4. Build the docker image      (docker build)
//  5. Push to Docker Hub          (docker login + docker push)
//
// + post-action : email en cas d'echec
// ==================================================================

pipeline {
    agent any

    // Nom de l'outil Maven declare dans
    // Manage Jenkins > Global Tool Configuration
    tools {
        maven 'Maven3'
    }

    environment {
        // ------------------------------------------------------------
        // A REMPLACER : ton identifiant Docker Hub
        // ------------------------------------------------------------
        DOCKER_HUB_USER = 'celo29'
        IMAGE_NAME      = "${DOCKER_HUB_USER}/triang7"
        IMAGE_TAG       = '1.0.0'
    }

    stages {

        // ---------- 1. Recuperation du code depuis GitHub ----------
        stage('git checkout') {
            steps {
                git credentialsId: 'git_credentials',
                    url: 'https://github.com/RTcello/triangle.git',
                    branch: 'main'
            }
        }

        // ---------- 2. Compilation Maven ----------
        stage('Compile') {
            steps {
                sh 'mvn compile'
            }
        }

        // ---------- 3. Tests unitaires ----------
        stage('Unit Test Execution') {
            steps {
                sh 'mvn test'
            }
        }

        // ---------- 4. Image Docker ----------
        stage('Build the docker image') {
            steps {
                sh "docker build --tag ${IMAGE_NAME}:${IMAGE_TAG} ."
            }
        }

        // ---------- 5. Publication sur Docker Hub ----------
        stage('Push to Docker Hub') {
            steps {
                withCredentials([string(credentialsId: 'dockerhubpass', variable: 'dockerHubPass')]) {
                    sh "docker login -u ${DOCKER_HUB_USER} -p \$dockerHubPass"
                    sh "docker push ${IMAGE_NAME}:${IMAGE_TAG}"
                }
            }
        }
    }

    // ---------- Post-action : notification par email ----------
    post {
        failure {
            emailext body: 'Ce Build $BUILD_NUMBER a échoué',
                     recipientProviders: [requestor()],
                     subject: 'build',
                     to: 'marcelorazafimanjato@gmail.com'
        }
    }
}
