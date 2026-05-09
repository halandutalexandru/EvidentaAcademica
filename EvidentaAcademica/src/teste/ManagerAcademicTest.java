package teste;

import model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Teste unitare pentru operațiunea complexă de verificare a creditelor.
 */
public class ManagerAcademicTest {

    private ManagerAcademic manager;
    private Student student;
    private Curs cursMate;
    private Curs cursFizica;
    private Curs cursInfo;

    @BeforeEach
    public void setUp() throws ExceptieSistemAcademic {
        manager = new ManagerAcademic();
        student = new Student("Popescu", "Ion", "ion@facultate.ro", 1);
        
        // Setup cursuri cu credite specifice. Total = 60
        cursMate = new Curs("M1", "Matematică", 20);
        cursMate.adaugaModul("Curs", 0.6);
        cursMate.adaugaModul("Seminar", 0.4);
        
        cursFizica = new Curs("F1", "Fizică", 25);
        cursFizica.adaugaModul("Curs", 1.0);
        
        cursInfo = new Curs("I1", "Informatică", 15);
        cursInfo.adaugaModul("Proiect", 1.0);
        
        student.inregistreazaLaCurs(cursMate);
        student.inregistreazaLaCurs(cursFizica);
        student.inregistreazaLaCurs(cursInfo);
    }

    @Test
    public void testPromovare_CreditePesteLimita() throws ExceptieSistemAcademic {
        // Obține 60 credite (> 45)
        student.adaugaNota(cursMate, cursMate.getModule().get(0), 10.0);
        student.adaugaNota(cursMate, cursMate.getModule().get(1), 10.0);
        
        student.adaugaNota(cursFizica, cursFizica.getModule().get(0), 8.0);
        student.adaugaNota(cursInfo, cursInfo.getModule().get(0), 9.0);

        List<Student> lista = Arrays.asList(student);
        manager.procesareTrecereAn(lista);

        assertEquals("Promovat", student.getStareScolara());
        assertEquals(2, student.getAnStudiu()); // A trecut în anul 2
    }

    @Test
    public void testPromovare_LimitaExacta() throws ExceptieSistemAcademic {
        // Obține fix 45 de credite (promovează Fizică(25) și Mate(20)). Pica Info.
        student.adaugaNota(cursMate, cursMate.getModule().get(0), 5.0);
        student.adaugaNota(cursMate, cursMate.getModule().get(1), 5.0); // Nota 5 la Mate
        
        student.adaugaNota(cursFizica, cursFizica.getModule().get(0), 6.0); // Nota 6 la Fizica
        
        student.adaugaNota(cursInfo, cursInfo.getModule().get(0), 4.0); // Pica la Info

        List<Student> lista = Arrays.asList(student);
        manager.procesareTrecereAn(lista);

        assertEquals("Promovat", student.getStareScolara());
        assertEquals(2, student.getAnStudiu());
    }

    @Test
    public void testRepetentie_LimitaExacta() throws ExceptieSistemAcademic {
        // Obține fix 30 de credite (promovează doar un curs imaginar de 30 credite)
        Curs cursComplex = new Curs("C1", "Curs Complex", 30);
        cursComplex.adaugaModul("Unic", 1.0);
        student.inregistreazaLaCurs(cursComplex);
        student.adaugaNota(cursComplex, cursComplex.getModule().get(0), 5.0);
        
        // Pica tot restul
        student.adaugaNota(cursMate, cursMate.getModule().get(0), 4.0);
        student.adaugaNota(cursMate, cursMate.getModule().get(1), 4.0);
        student.adaugaNota(cursFizica, cursFizica.getModule().get(0), 3.0);
        student.adaugaNota(cursInfo, cursInfo.getModule().get(0), 2.0);

        List<Student> lista = Arrays.asList(student);
        manager.procesareTrecereAn(lista);

        assertEquals("Repetent", student.getStareScolara());
        assertEquals(1, student.getAnStudiu()); // Ramane in anul 1
    }

    @Test
    public void testExmatriculare_SubLimitaRepetentiei() throws ExceptieSistemAcademic {
        // Obține 20 credite (Mate) < 30 (limita de repetenție)
        student.adaugaNota(cursMate, cursMate.getModule().get(0), 8.0);
        student.adaugaNota(cursMate, cursMate.getModule().get(1), 8.0);
        
        // Pica Fizica și Info
        student.adaugaNota(cursFizica, cursFizica.getModule().get(0), 2.0);
        student.adaugaNota(cursInfo, cursInfo.getModule().get(0), 4.0);

        List<Student> lista = Arrays.asList(student);
        manager.procesareTrecereAn(lista);

        assertEquals("Exmatriculat", student.getStareScolara());
    }

    @Test
    public void testPondereNote_CalculEronatAruncaExceptie() {
        Exception exception = assertThrows(ExceptieSistemAcademic.class, () -> {
            Curs cursEronat = new Curs("E1", "Eronat", 10);
            cursEronat.adaugaModul("M1", 0.6);
            cursEronat.adaugaModul("M2", 0.5); // Suma = 1.1 > 1.0
        });

        assertTrue(exception.getMessage().contains("Suma ponderilor"));
    }

    @Test
    public void testValoareNotaInvalida_AruncaExceptie() {
        Exception exception = assertThrows(ExceptieSistemAcademic.class, () -> {
            student.adaugaNota(cursMate, cursMate.getModule().get(0), 11.0); // Nota peste 10
        });

        assertTrue(exception.getMessage().contains("între 1.0 și 10.0"));
        
        Exception exception2 = assertThrows(ExceptieSistemAcademic.class, () -> {
            student.adaugaNota(cursMate, cursMate.getModule().get(0), -2.0); // Nota negativa
        });

        assertTrue(exception2.getMessage().contains("între 1.0 și 10.0"));
    }
}
