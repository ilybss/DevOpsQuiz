package quiz;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class GestionScore {
    private String cheminFichier;

    public GestionScore(String cheminFichier) {
        this.cheminFichier = cheminFichier;
    }

    public void enregistrerScore(String pseudo, int score, int total) {
        try {
            File fichier = new File(cheminFichier);
            if (fichier.getParentFile() != null) {
                fichier.getParentFile().mkdirs();
            }

            DateTimeFormatter format = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            String date = LocalDateTime.now().format(format);

            FileWriter writer = new FileWriter(fichier, true);
            writer.write(pseudo + " - " + score + "/" + total + " (" + date + ")\n");
            writer.close();

            System.out.println("[LOG INFO] Score enregistré pour " + pseudo);
        } catch (IOException e) {
            System.err.println("[LOG ERREUR] Impossible d'écrire dans le fichier des scores : " + e.getMessage());
        }
    }

    public List<String> lireScores() {
        List<String> liste = new ArrayList<>();
        File fichier = new File(cheminFichier);

        if (!fichier.exists()) {
            return liste;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(fichier));
            String ligne;
            while ((ligne = reader.readLine()) != null) {
                liste.add(ligne);
            }
            reader.close();
        } catch (IOException e) {
            System.err.println("[LOG ERREUR] Impossible de lire les scores : " + e.getMessage());
        }
        return liste;
    }
}
