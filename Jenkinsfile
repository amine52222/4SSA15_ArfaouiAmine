
pipeline {
    agent any

    tools {
        maven 'M2_HOME'
        jdk 'JAVA_HOME'
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build Maven') {
            steps {
                dir('backend') {
                    sh 'mvn clean install'
                }
            }
        }

        stage('SonarQube Analysis') {
            steps {
                dir('backend') {
                    withCredentials([string(
                        credentialsId: 'sonar-token',
                        variable: 'SONAR_TOKEN'
                    )]) {
                        sh '''
                            test -f target/site/jacoco/jacoco.xml || {
                                echo "ERROR: JaCoCo coverage report not found!"
                                exit 1
                            }

                            mvn org.sonarsource.scanner.maven:sonar-maven-plugin:5.9.0.7382:sonar \
                              -Dsonar.projectKey=Amine-Arfaoui-backend \
                              -Dsonar.projectName=Amine-Arfaoui-backend \
                              -Dsonar.host.url=http://localhost:9000 \
                              -Dsonar.coverage.jacoco.xmlReportPaths=target/site/jacoco/jacoco.xml \
                              -Dsonar.token="$SONAR_TOKEN"
                        '''
                    }
                }
            }
        }

        stage('Docker Build and Push') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_PASSWORD'
                )]) {
                    sh '''
                        set +x
                        trap 'docker logout || true' EXIT

                        echo "$DOCKERHUB_PASSWORD" | docker login \
                            -u "$DOCKERHUB_USERNAME" --password-stdin

                        docker build \
                            -t "$DOCKERHUB_USERNAME/arfaouiamine-4ssa15-gestionprojets:latest" \
                            ./backend

                        docker push \
                            "$DOCKERHUB_USERNAME/arfaouiamine-4ssa15-gestionprojets:latest"
                    '''
                }
            }
        }

        stage('Deploy') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-credentials',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_PASSWORD'
                )]) {
                    sh '''
                        set +x
                        trap 'docker logout || true' EXIT

                        echo "$DOCKERHUB_PASSWORD" | docker login \
                            -u "$DOCKERHUB_USERNAME" --password-stdin

                        docker compose \
                            -p devops-appgestiondesprojets \
                            -f "$WORKSPACE/docker-compose.yml" \
                            pull backend

                        docker compose \
                            -p devops-appgestiondesprojets \
                            -f "$WORKSPACE/docker-compose.yml" \
                            up -d --no-build backend
                    '''
                }
            }
        }
    }
}
