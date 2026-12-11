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
                script {
                    load 'ci/sonar.groovy'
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
                script {
                    load 'ci/docker.groovy'
                }
            }
        }
    }
}
