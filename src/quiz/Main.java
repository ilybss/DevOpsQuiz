package quiz;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("[LOG INFO] Démarrage de l'application DevOps Quiz");
        JeuQuiz jeu = new JeuQuiz();
        GestionScore gestionScore = new GestionScore("data/scores.txt");

        if (args.length > 0 && args[0].equals("--test-auto")) {
            System.out.println("[LOG INFO] Vérification automatique : " + jeu.getToutesLesQuestions().size() + " questions chargées.");
            System.exit(0);
        }

        if (args.length > 0 && args[0].equals("--erreur")) {
            System.err.println("[LOG ERREUR] Échec critique : impossible d'accéder au dossier /root/scores.txt (Accès refusé)");
            System.exit(1);
        }

        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;

        while (continuer) {
            System.out.println("\nDEVOPS QUIZ");
            System.out.println("1. Commencer un quiz");
            System.out.println("2. Consulter les règles");
            System.out.println("3. Afficher les meilleurs scores");
            System.out.println("4. Quitter");
            System.out.print("Votre choix : ");

            String choix = scanner.nextLine().trim();

            if (choix.equals("1")) {
                jouerPartie(scanner, jeu, gestionScore);
            } else if (choix.equals("2")) {
                System.out.println("\n--- RÈGLES ---");
                System.out.println("1. Choisissez une catégorie ou General.");
                System.out.println("2. Répondez aux 10 questions avec A, B, C ou D.");
                System.out.println("3. 1 bonne réponse = 1 point.");
            } else if (choix.equals("3")) {
                System.out.println("\n--- MEILLEURS SCORES ---");
                List<String> scores = gestionScore.lireScores();
                if (scores.isEmpty()) {
                    System.out.println("Aucun score enregistré.");
                } else {
                    for (String s : scores) {
                        System.out.println(s);
                    }
                }
            } else if (choix.equals("4")) {
                System.out.println("[LOG INFO] Fermeture de l'application.");
                System.out.println("Au revoir !");
                continuer = false;
            } else {
                System.err.println("[LOG WARN] Choix menu invalide : " + choix);
                System.out.println("Erreur : veuillez taper 1, 2, 3 ou 4.");
            }
        }
        scanner.close();
    }

    private static void jouerPartie(Scanner scanner, JeuQuiz jeu, GestionScore gestionScore) {
        System.out.print("\nVotre pseudonyme : ");
        String pseudo = scanner.nextLine().trim();
        if (pseudo.isEmpty()) {
            pseudo = "Anonyme";
        }

        String categorie = "";
        while (true) {
            System.out.println("Catégories disponibles : General, Linux, Git, DevOps, Jenkins, Docker");
            System.out.print("Votre choix de catégorie : ");
            categorie = scanner.nextLine().trim();
            if (jeu.categorieValide(categorie)) {
                break;
            }
            System.err.println("[LOG WARN] Catégorie inconnue : " + categorie);
            System.out.println("Catégorie invalide, recommencez.");
        }

        List<Question> questionsPartie = jeu.preparerPartie(categorie);
        List<Character> reponses = new ArrayList<>();

        for (int i = 0; i < questionsPartie.size(); i++) {
            Question q = questionsPartie.get(i);
            System.out.println("\nQuestion " + (i + 1) + "/10 (" + q.getCategorie() + ") : " + q.getTexte());
            for (String option : q.getChoix()) {
                System.out.println("  " + option);
            }

            String rep;
            while (true) {
                System.out.print("Votre réponse (A, B, C ou D) : ");
                rep = scanner.nextLine().trim();
                if (jeu.saisieReponseValide(rep)) {
                    break;
                }
                System.err.println("[LOG WARN] Saisie incorrecte : " + rep);
                System.out.println("Saisie invalide ! Tapez A, B, C ou D.");
            }

            char lettre = Character.toUpperCase(rep.charAt(0));
            reponses.add(lettre);

            if (q.verifierReponse(lettre)) {
                System.out.println("Bonne réponse !");
            } else {
                System.out.println("Faux ! La bonne réponse était " + q.getBonneReponse());
            }
        }

        int score = jeu.calculerScore(questionsPartie, reponses);
        int pourcentage = score * 10;

        System.out.println("\n--- FIN DE PARTIE ---");
        System.out.println("Note : " + score + "/10 (" + pourcentage + "%)");
        if (score >= 5) {
            System.out.println("Bravo " + pseudo + ", quiz réussi !");
        } else {
            System.out.println("Dommage " + pseudo + ", il faut encore réviser !");
        }

        System.out.println("[LOG INFO] Fin de partie pour " + pseudo + " avec " + score + "/10");
        gestionScore.enregistrerScore(pseudo, score, 10);
    }
}
