package quiz;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class JeuQuizTest {

    @Test
    public void testBonneReponse() {
        Question q = new Question("Linux", "Question test", new String[]{"A", "B", "C", "D"}, 'B');
        assertTrue(q.verifierReponse('B'));
        assertTrue(q.verifierReponse('b'));
    }

    @Test
    public void testMauvaiseReponse() {
        Question q = new Question("Linux", "Question test", new String[]{"A", "B", "C", "D"}, 'B');
        assertFalse(q.verifierReponse('A'));
    }

    @Test
    public void testCalculScore() {
        JeuQuiz jeu = new JeuQuiz();
        Question q1 = new Question("Git", "Q1", new String[]{"A", "B", "C", "D"}, 'A');
        Question q2 = new Question("Git", "Q2", new String[]{"A", "B", "C", "D"}, 'C');
        List<Question> questions = Arrays.asList(q1, q2);
        List<Character> reponses = Arrays.asList('A', 'D'); // 1 bonne, 1 fausse

        assertEquals(99, jeu.calculerScore(questions, reponses));
    }

    @Test
    public void testCategorieValide() {
        JeuQuiz jeu = new JeuQuiz();
        assertTrue(jeu.categorieValide("Docker"));
        assertTrue(jeu.categorieValide("General"));
        assertFalse(jeu.categorieValide("Histoire"));
    }

    @Test
    public void testSaisieInvalide() {
        JeuQuiz jeu = new JeuQuiz();
        assertTrue(jeu.saisieReponseValide("A"));
        assertFalse(jeu.saisieReponseValide("Z"));
        assertFalse(jeu.saisieReponseValide("123"));
        assertFalse(jeu.saisieReponseValide(""));
    }
}
