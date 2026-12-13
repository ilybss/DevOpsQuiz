# DevOpsQuiz - Projet CI/CD Java, Jenkins & Docker

Application console Java (20 questions DevOps) avec persistance des scores, tests unitaires JUnit 5 sans Maven, integration continue sous Jenkins et deploiement conteneurise via Docker.

## Structure du projet
- src/quiz/ : Code source Java (Main, JeuQuiz, Question, GestionScore)
- test/quiz/ : Tests unitaires JUnit 5 (JeuQuizTest)
- lib/ : Bibliotheque autonome JUnit Platform Console Standalone
- data/ : Stockage persistant des scores (scores.txt)
- Dockerfile : Image d'execution legere (eclipse-temurin:21-jre-alpine)
- Jenkinsfile : Pipeline CI/CD declaratif (Compilation, Tests JUnit, Deploiement Docker)

## Execution manuelle (sans Maven)
- Compilation : javac -d build/classes src/quiz/*.java
- Tests JUnit 5 : java -jar lib/junit-platform-console-standalone-1.10.2.jar execute --class-path build/classes:build/test-classes --scan-class-path
- Lancement : java -cp build/classes quiz.Main

## Execution via Docker
- Construction : docker build -t devops-quiz:latest .
- Volume : docker volume create quiz-scores
- Lancement : docker run -it --rm -v quiz-scores:/app/data devops-quiz:latest
