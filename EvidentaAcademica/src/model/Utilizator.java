package model;

import java.util.UUID;

/**
 * Clasa de bază pentru toți actorii sistemului.
 * Demonstrează relația de Generalizare din modelul UML.
 */
public abstract class Utilizator {
    private String id;
    private String nume;
    private String prenume;
    private String email;

    public Utilizator(String nume, String prenume, String email) {
        this.id = UUID.randomUUID().toString();
        this.nume = nume;
        this.prenume = prenume;
        this.email = email;
    }

    public String getId() {
        return id;
    }

    public String getNume() {
        return nume;
    }

    public String getPrenume() {
        return prenume;
    }

    public String getEmail() {
        return email;
    }

    /**
     * Metodă abstractă care impune fiecărei subclase implementarea unei acțiuni specifice de validare.
     */
    public abstract void valideazaContul();
}
