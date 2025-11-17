pipeline {
    agent any
    environment {
        DOCKERHUB = credentials('dockerhub-credentials')  // à créer dans Jenkins
        IMAGE     = "masterw/student-api"
        TAG       = "${BUILD_NUMBER}"
        SONAR_TOKEN = credentials('sonarqube-token')
    }

    stages {
        stage('Checkout') {
            steps { git url: 'https://github.com/masterw/student-api.git', branch: 'main' }
        }

        stage('Build & Test') {
            steps { sh './mvnw -B verify' }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh './mvnw sonar:sonar -Dsonar.login=${SONAR_TOKEN}'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 2, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Build & Push Docker') {
            steps {
                sh "docker build -t ${IMAGE}:${TAG} -t ${IMAGE}:latest ."
                sh 'echo $DOCKERHUB_PSW | docker login -u $DOCKERHUB_USR --password-stdin'
                sh "docker push ${IMAGE}:${TAG}"
                sh "docker push ${IMAGE}:latest"
            }
        }

        stage('Trivy Scan') {
            steps {
                sh "trivy image --exit-code 1 --severity HIGH,CRITICAL ${IMAGE}:${TAG}"
            }
        }

        stage('Deploy Local') {
            steps {
                sh '''
                docker stop student-api || true
                docker rm student-api || true
                docker run -d --name student-api -p 8085:8080 \
                  --network bridge \
                  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/studentdb \
                  ${IMAGE}:${TAG}
                '''
            }
        }
    }

    post {
        always {
            junit 'target/surefire-reports/**/*.xml'
            cleanWs()
        }
    }
}
