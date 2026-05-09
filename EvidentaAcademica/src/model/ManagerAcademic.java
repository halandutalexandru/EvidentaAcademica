package model;

import java.util.List;

/**
 * Controlează fluxurile de business la nivel înalt.
 */
public class ManagerAcademic {
    
    // Reguli de business
    public static final int CREDITE_PENTRU_PROMOVARE = 45;
    public static final int CREDITE_PENTRU_REPETENTIE = 30;

    /**
     * Execută operația complexă din Diagrama de Activitate: Verificarea creditelor pentru trecerea în anul următor.
     */
    public void procesareTrecereAn(List<Student> studenti) {
        for (Student student : studenti) {
            int totalCredite = calculeazaCrediteAcumulate(student);

            // Punct de decizie 1
            if (totalCredite >= CREDITE_PENTRU_PROMOVARE) {
                student.setStareScolara("Promovat");
                student.setAnStudiu(student.getAnStudiu() + 1);
            } 
            // Punct de decizie 2
            else if (totalCredite >= CREDITE_PENTRU_REPETENTIE) {
                student.setStareScolara("Repetent");
            } 
            // Cazul final (ramura Else)
            else {
                student.setStareScolara("Exmatriculat");
            }
        }
    }

    /**
     * Calculează totalul creditelor obținute la cursurile promovate.
     * Un curs este promovat dacă nota finală este >= 5.0.
     */
    public int calculeazaCrediteAcumulate(Student student) {
        int credite = 0;
        
        for (Curs curs : student.getIstoricNote().keySet()) {
            double notaFinala = student.calculeazaNotaFinalaCurs(curs);
            if (notaFinala >= 5.0) {
                credite += curs.getCredite();
            }
        }
        
        return credite;
    }
}
