package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Componentă a Facultății (Compoziție).
 */
public class Departament {
    private String nume;
    private List<Profesor> profesori;

    public Departament(String nume) {
        this.nume = nume;
        this.profesori = new ArrayList<>();
    }

    public void adaugaProfesor(Profesor profesor) {
        this.profesori.add(profesor);
    }

    public String getNume() {
        return nume;
    }

    public List<Profesor> getProfesori() {
        return profesori;
    }
}
