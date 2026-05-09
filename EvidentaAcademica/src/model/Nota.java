package model;

/**
 * Reprezintă nota obținută de un student la un modul specific al unui curs.
 */
public class Nota {
    private Modul modul;
    private double valoare;

    public Nota(Modul modul, double valoare) throws ExceptieSistemAcademic {
        if (valoare < 1.0 || valoare > 10.0) {
            throw new ExceptieSistemAcademic("Nota trebuie să fie cuprinsă între 1.0 și 10.0");
        }
        this.modul = modul;
        this.valoare = valoare;
    }

    public Modul getModul() {
        return modul;
    }

    public double getValoare() {
        return valoare;
    }
}
