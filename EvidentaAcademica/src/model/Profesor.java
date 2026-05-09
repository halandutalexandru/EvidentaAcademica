package model;

/**
 * Clasa Profesor derivată din Utilizator.
 */
public class Profesor extends Utilizator {
    private String titluAcademic;

    public Profesor(String nume, String prenume, String email, String titluAcademic) {
        super(nume, prenume, email);
        this.titluAcademic = titluAcademic;
    }

    @Override
    public void valideazaContul() {
        // Validare specifică profesor
    }

    public String getTitluAcademic() {
        return titluAcademic;
    }
}
