package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clasa Student derivată din Utilizator.
 */
public class Student extends Utilizator {
    private int anStudiu;
    private String stareScolara; // Activ, Repetent, Exmatriculat

    // Asociere cu Curs și Nota (Situație școlară internă)
    // Pentru un Curs avem o listă de Note (la modulele cursului)
    private Map<Curs, List<Nota>> istoricNote;

    public Student(String nume, String prenume, String email, int anStudiu) {
        super(nume, prenume, email);
        this.anStudiu = anStudiu;
        this.stareScolara = "Activ";
        this.istoricNote = new HashMap<>();
    }

    @Override
    public void valideazaContul() {
        // Logica specifică studentului (ex: verificare adresă email instituțională)
    }

    public void inregistreazaLaCurs(Curs curs) {
        if (!istoricNote.containsKey(curs)) {
            istoricNote.put(curs, new ArrayList<>());
        }
    }

    public void adaugaNota(Curs curs, Modul modul, double valoare) throws ExceptieSistemAcademic {
        if (!istoricNote.containsKey(curs)) {
            throw new ExceptieSistemAcademic("Studentul nu este înscris la cursul " + curs.getDenumire());
        }
        if (!curs.getModule().contains(modul)) {
            throw new ExceptieSistemAcademic("Modulul nu aparține acestui curs.");
        }
        Nota nota = new Nota(modul, valoare);
        istoricNote.get(curs).add(nota);
    }

    /**
     * Logica de calcul a notei finale pentru un curs.
     */
    public double calculeazaNotaFinalaCurs(Curs curs) {
        List<Nota> note = istoricNote.get(curs);
        if (note == null || note.isEmpty()) {
            return 0.0;
        }

        double notaFinala = 0.0;
        for (Nota nota : note) {
            notaFinala += nota.getValoare() * nota.getModul().getPondereInNotaFinala();
        }
        return notaFinala;
    }

    /**
     * Logica complexă: Calculare medie ponderată pentru bursă (doar la cursuri finalizate / trecute).
     */
    public double calculareMediaPonderata() {
        double sumaNoteCredite = 0;
        int sumaCredite = 0;

        for (Curs curs : istoricNote.keySet()) {
            double notaFinala = calculeazaNotaFinalaCurs(curs);
            if (notaFinala >= 5.0) { // Doar cele promovate? Sau se pun și restanțele? Depinde de regulament.
                sumaNoteCredite += notaFinala * curs.getCredite();
                sumaCredite += curs.getCredite();
            }
        }
        
        if (sumaCredite == 0) return 0.0;
        return sumaNoteCredite / sumaCredite;
    }

    public Map<Curs, List<Nota>> getIstoricNote() {
        return istoricNote;
    }

    public int getAnStudiu() {
        return anStudiu;
    }

    public void setAnStudiu(int anStudiu) {
        this.anStudiu = anStudiu;
    }

    public String getStareScolara() {
        return stareScolara;
    }

    public void setStareScolara(String stareScolara) {
        this.stareScolara = stareScolara;
    }
}
