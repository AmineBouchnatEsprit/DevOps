pipeline {
    agent any

    tools {
        jdk 'jdk21'
        maven 'maven'
    }

    triggers {
        githubPush()
    }

    stages {
        stage('Récupération du projet') {
            steps {
                git branch: 'main',
                    url: 'https://github.com/AmineBouchnatEsprit/DevOps.git'
            }
        }

        stage('Génération du livrable') {
            steps {
                dir('backend') {
                    sh "mvn clean package -Dtest='!BackendApplicationTests'"
                }
            }
        }

        stage('Analyse SonarQube') {
            steps {
                dir('backend') {
                    withCredentials([string(credentialsId: 'sonar-token', variable: 'SONAR_TOKEN')]) {
                        sh '''
                            mvn sonar:sonar \
                              -Dsonar.projectKey=studentmang \
                              -Dsonar.projectName=studentmang \
                              -Dsonar.host.url=http://localhost:9000 \
                              -Dsonar.token=$SONAR_TOKEN
                        '''
                    }
                }
            }
        }

        stage('Création de l\'image Docker') {
            steps {
                dir('backend') {
                    sh "docker build -t studentmang-app:${BUILD_NUMBER} -t studentmang-app:latest ."
                }
            }
        }

        stage('Push de l\'image sur Docker Hub') {
            steps {
                withCredentials([usernamePassword(credentialsId: 'dockerhub-creds',
                                                  usernameVariable: 'DH_USER',
                                                  passwordVariable: 'DH_PASS')]) {
                    sh '''
                        echo "$DH_PASS" | docker login -u "$DH_USER" --password-stdin
                        docker tag studentmang-app:$BUILD_NUMBER $DH_USER/studentmang-app:$BUILD_NUMBER
                        docker tag studentmang-app:latest $DH_USER/studentmang-app:latest
                        docker push $DH_USER/studentmang-app:$BUILD_NUMBER
                        docker push $DH_USER/studentmang-app:latest
                    '''
                }
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
        }
        always {
            sh 'docker logout || true'
        }
    }
}
