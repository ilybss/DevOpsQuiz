package quiz;

public class Question {
    private String categorie;
    private String texte;
    private String[] choix;
    private char bonneReponse;

    public Question(String categorie, String texte, String[] choix, char bonneReponse) {
        this.categorie = categorie;
        this.texte = texte;
        this.choix = choix;
        this.bonneReponse = Character.toUpperCase(bonneReponse);
    }

    public String getCategorie() {
        return categorie;
    }

    public String getTexte() {
        return texte;
    }

    public String[] getChoix() {
        return choix;
    }

    public char getBonneReponse() {
        return bonneReponse;
    }

    public boolean verifierReponse(char rep) {
        return Character.toUpperCase(rep) == bonneReponse;
    }
}
