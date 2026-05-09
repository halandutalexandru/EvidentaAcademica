package model;

/**
 * Componentă a unui curs (ex: Seminar, Curs, Laborator).
 * Demonstrează relația de Compoziție din modelul UML (Curs -> Modul).
 */
public class Modul {
    private String denumire;
    private double pondereInNotaFinala; // Ex: 0.4 pentru 40%

    public Modul(String denumire, double pondereInNotaFinala) throws ExceptieSistemAcademic {
        if (pondereInNotaFinala <= 0.0 || pondereInNotaFinala > 1.0) {
            throw new ExceptieSistemAcademic("Ponderea trebuie să fie strict mai mare ca 0 și mai mică sau egală cu 1");
        }
        this.denumire = denumire;
        this.pondereInNotaFinala = pondereInNotaFinala;
    }

    public String getDenumire() {
        return denumire;
    }

    public double getPondereInNotaFinala() {
        return pondereInNotaFinala;
    }
}
