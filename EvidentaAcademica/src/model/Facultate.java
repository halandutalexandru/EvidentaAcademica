package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Reprezintă o facultate.
 * Demonstrează relația de Compoziție cu clasa Departament.
 */
public class Facultate {
    private String nume;
    private List<Departament> departamente;

    public Facultate(String nume) {
        this.nume = nume;
        this.departamente = new ArrayList<>();
    }

    public void infiinteazaDepartament(String numeDepartament) {
        Departament departamentNou = new Departament(numeDepartament);
        this.departamente.add(departamentNou);
    }

    public List<Departament> getDepartamente() {
        return departamente;
    }

    public String getNume() {
        return nume;
    }
}
