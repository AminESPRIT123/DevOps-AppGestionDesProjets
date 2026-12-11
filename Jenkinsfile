pipeline {
    agent any

    environment {
        IMAGE_NAME = 'mohamedaminebensalem_4actuariat_gestiondesprojets'
    }

    stages {
        stage('Tests et couverture JaCoCo') {
            steps {
                dir('backend') {
                    sh 'mvn -B clean test -Dtest=EntrepriseServiceImplTest'
                    sh 'test -s target/site/jacoco/jacoco.xml'
                }
            }
            post {
                always {
                    junit testResults: 'backend/target/surefire-reports/TEST-*.xml',
                          allowEmptyResults: true
                }
                success {
                    archiveArtifacts artifacts: 'backend/target/site/jacoco/**'
                }
            }
        }

        stage('SonarQube') {
            steps {
                dir('backend') {
                    withSonarQubeEnv(
                        installationName: 'SonarQube',
                        credentialsId: 'sonar-token-gestion-projets'
                    ) {
                        sh 'mvn -B org.sonarsource.scanner.maven:sonar-maven-plugin:sonar -Dsonar.projectKey=DevOps---App-Gestion-des-Projets -Dsonar.projectName="Gestion des Projets" -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml'
                    }
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Docker Build') {
            steps {
                dir('backend') {
                    sh 'mvn -B package -DskipTests'
                    sh 'ls -lh target/backend-1.0.0.jar'
                }
                sh 'docker build -t "$IMAGE_NAME:$BUILD_NUMBER" ./backend'
                sh 'docker image inspect "$IMAGE_NAME:$BUILD_NUMBER" --format "{{.Id}}"'
            }
        }
    }
}
