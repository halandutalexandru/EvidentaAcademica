package model;

/**
 * Clasa Administrator derivată din Utilizator.
 */
public class Administrator extends Utilizator {
    private String rolSistem;

    public Administrator(String nume, String prenume, String email, String rolSistem) {
        super(nume, prenume, email);
        this.rolSistem = rolSistem;
    }

    @Override
    public void valideazaContul() {
        // Validare specifică administrator
    }

    public void aprobaCurs(Curs curs) {
        if (curs.getStare() == StareCurs.IN_ASTEPTARE) {
            curs.setStare(StareCurs.ACTIV);
        }
    }
}
