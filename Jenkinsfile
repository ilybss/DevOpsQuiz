pipeline {
    agent any

    stages {
        stage('Compilation') {
            steps {
                sh '''
                    rm -rf build
                    mkdir -p build/classes build/test-classes
                    javac -d build/classes src/quiz/*.java
                '''
            }
        }

        stage('Tests JUnit') {
            steps {
                sh '''
                    javac -cp "build/classes:lib/junit-platform-console-standalone-1.10.2.jar" -d build/test-classes test/quiz/*.java
                    java -jar lib/junit-platform-console-standalone-1.10.2.jar execute --class-path "build/classes:build/test-classes" --scan-class-path
                '''
            }
        }

        stage('Deploiement Docker') {
            steps {
                sh '''
                    docker build --no-cache -t devops-quiz:latest .
                    docker volume create quiz-scores || true
                    docker run --rm -v quiz-scores:/app/data devops-quiz:latest --test-auto
                '''
            }
        }
    }
}
