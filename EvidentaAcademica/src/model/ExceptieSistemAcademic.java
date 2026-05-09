package model;

/**
 * Excepție personalizată pentru gestionarea erorilor logice de business din sistemul academic.
 */
public class ExceptieSistemAcademic extends Exception {
    public ExceptieSistemAcademic(String mesaj) {
        super(mesaj);
    }
}
