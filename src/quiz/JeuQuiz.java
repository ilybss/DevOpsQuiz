package quiz;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JeuQuiz {
    private List<Question> questions;

    public JeuQuiz() {
        questions = new ArrayList<>();
        chargerQuestions();
    }

    private void chargerQuestions() {
        // 4 questions Linux
        questions.add(new Question("Linux", "Quelle commande affiche le dossier actuel ?", new String[]{"A. ls", "B. pwd", "C. cd", "D. dir"}, 'B'));
        questions.add(new Question("Linux", "Quelle commande change les droits d'un fichier ?", new String[]{"A. chown", "B. chmod", "C. chgrp", "D. perm"}, 'C'));
        questions.add(new Question("Linux", "Quelle commande affiche les processus en cours ?", new String[]{"A. top", "B. list", "C. proc", "D. run"}, 'A'));
        questions.add(new Question("Linux", "Comment supprimer un dossier non vide ?", new String[]{"A. rm", "B. rmdir", "C. rm -rf", "D. del"}, 'C'));

        // 4 questions Git
        questions.add(new Question("Git", "Quelle commande crée et bascule sur une nouvelle branche ?", new String[]{"A. git branch", "B. git checkout -b", "C. git init", "D. git merge"}, 'B'));
        questions.add(new Question("Git", "Comment envoyer ses commits sur GitHub ?", new String[]{"A. git send", "B. git upload", "C. git push", "D. git pull"}, 'C'));
        questions.add(new Question("Git", "Quel fichier ignore les fichiers compilés ?", new String[]{"A. .gitignore", "B. .ignore", "C. git.txt", "D. exclude"}, 'A'));
        questions.add(new Question("Git", "Comment créer un tag de version ?", new String[]{"A. git version", "B. git tag -a", "C. git release", "D. git mark"}, 'B'));

        // 4 questions DevOps
        questions.add(new Question("DevOps", "Que veut dire CI ?", new String[]{"A. Code Integration", "B. Continuous Integration", "C. Code Integration", "D. Cloud Infrastructure"}, 'B'));
        questions.add(new Question("DevOps", "Quelle étape vient après TEST ?", new String[]{"A. PLAN", "B. CODE", "C. RELEASE", "D. MONITOR"}, 'C'));
        questions.add(new Question("DevOps", "A quoi sert le monitoring ?", new String[]{"A. Compiler", "B. Surveiller l'application et les logs", "C. Coder", "D. Tester"}, 'B'));
        questions.add(new Question("DevOps", "Que veut dire CD ?", new String[]{"A. Continuous Deployment", "B. Code Design", "C. Cloud Data", "D. Central Dev"}, 'A'));

        // 4 questions Jenkins
        questions.add(new Question("Jenkins", "Comment s'appelle le fichier de pipeline Jenkins ?", new String[]{"A. jenkins.yml", "B. Jenkinsfile", "C. build.xml", "D. pom.xml"}, 'B'));
        questions.add(new Question("Jenkins", "Qu'est-ce qui déclenche Jenkins après un git push ?", new String[]{"A. Un Webhook", "B. Un Dockerfile", "C. Un JAR", "D. Un Tag"}, 'A'));
        questions.add(new Question("Jenkins", "Quelle instruction lance une commande Linux dans Jenkins ?", new String[]{"A. run", "B. cmd", "C. sh", "D. bash"}, 'C'));
        questions.add(new Question("Jenkins", "Peut-on utiliser Jenkins sans Maven ?", new String[]{"A. Non jamais", "B. Oui avec javac", "C. Seulement en Python", "D. Uniquement sous Windows"}, 'B'));

        // 4 questions Docker
        questions.add(new Question("Docker", "Quelle commande construit une image Docker ?", new String[]{"A. docker run", "B. docker build", "C. docker start", "D. docker make"}, 'B'));
        questions.add(new Question("Docker", "Comment garder les données même si le conteneur est supprimé ?", new String[]{"A. Un réseau", "B. Un volume", "C. Une image", "D. Un tag"}, 'B'));
        questions.add(new Question("Docker", "Comment voir les logs d'un conteneur ?", new String[]{"A. docker logs", "B. docker show", "C. docker text", "D. docker ps"}, 'A'));
        questions.add(new Question("Docker", "Quel mot-clé définit l'image de base dans un Dockerfile ?", new String[]{"A. START", "B. BASE", "C. FROM", "D. IMAGE"}, 'C'));
    }

    public List<Question> getToutesLesQuestions() {
        return questions;
    }

    public boolean categorieValide(String cat) {
        if (cat == null) return false;
        String c = cat.trim();
        return c.equalsIgnoreCase("General") || c.equalsIgnoreCase("Linux") ||
               c.equalsIgnoreCase("Git") || c.equalsIgnoreCase("DevOps") ||
               c.equalsIgnoreCase("Jenkins") || c.equalsIgnoreCase("Docker");
    }

    public boolean saisieReponseValide(String saisie) {
        if (saisie == null) return false;
        String s = saisie.trim().toUpperCase();
        return s.equals("A") || s.equals("B") || s.equals("C") || s.equals("D");
    }

    public List<Question> preparerPartie(String categorie) {
        List<Question> selection = new ArrayList<>();

        if (categorie.equalsIgnoreCase("General")) {
            selection.addAll(questions);
        } else {
            for (Question q : questions) {
                if (q.getCategorie().equalsIgnoreCase(categorie.trim())) {
                    selection.add(q);
                }
            }
            List<Question> autres = new ArrayList<>(questions);
            autres.removeAll(selection);
            Collections.shuffle(autres);
            for (Question q : autres) {
                if (selection.size() < 10) {
                    selection.add(q);
                }
            }
        }

        Collections.shuffle(selection);
        return selection.subList(0, 10);
    }

    public int calculerScore(List<Question> listeQuestions, List<Character> reponsesJoueur) {
        int score = 0;
        for (int i = 0; i < listeQuestions.size(); i++) {
            if (i < reponsesJoueur.size()) {
                if (listeQuestions.get(i).verifierReponse(reponsesJoueur.get(i))) {
                    score++;
                }
            }
        }
        return score;
    }
}
