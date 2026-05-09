# Descrierea Diagramelor UML: Evidența Creditelor și Progresului Academic

Acest document descrie diagramele UML aferente sistemului academic, dezvoltate pe baza principiilor de programare orientată obiect (Model-Driven Development).

## 1. Diagrama Cazurilor de Utilizare (Use Case Diagram)
Diagrama prezintă interacțiunile dintre actorii principali și sistem:
*   **Actori**: `Student`, `Profesor`, `Administrator` (toți derivă dintr-un actor general `Utilizator`).
*   **Cazuri de utilizare specifice**:
    *   **Înregistrare note semestriale**: Actorul `Profesor` introduce notele pentru `Student` la un anumit `Modul` din cadrul unui `Curs`. Această operație implică o validare a limitei notelor (1-10).
    *   **Calcul punctaj credite pentru bursă**: Actorul `Student` poate declanșa calculul mediei ponderate. Media se obține înmulțind nota fiecărui curs cu numărul său de credite și împărțind la totalul creditelor.
    *   **Gestionare plan de învățământ**: Actorul `Administrator` poate crea cursuri noi, poate aloca module și seta starea acestora.
    *   **Verificare eligibilitate trecere în anul următor**: Sistemul evaluează creditele acumulate de student pe parcursul anului universitar curent.
    *   **Aprobare stare curs**: Actorul `Administrator` evaluează cererile de noi cursuri și le modifică starea din *În așteptare* în *Activ*.

## 2. Diagrama de Clase (Class Diagram)
Diagrama ilustrează arhitectura internă a aplicației prin relații structurale solide:
*   **Generalizare**: Există o clasă de bază abstractă `Utilizator` care encapsulează atributele comune (ex. `id`, `nume`). Clasele `Student`, `Profesor` și `Administrator` moștenesc această clasă de bază.
*   **Compoziție**:
    *   `Facultate` ♦—> `Departament`: Facultatea deține controlul absolut al ciclului de viață al departamentelor sale. Dacă facultatea este dizolvată, departamentele dispar.
    *   `Curs` ♦—> `Modul`: Un curs este format din mai multe module (ex. Curs teoretic, Seminar, Laborator). Modulele nu pot exista independent de un curs.
*   **Asociere**:
    *   `Student` —> `Nota`: Un student obține note la diferite discipline.
    *   `ManagerAcademic` —> `Student`: Clasa de management procesează colecțiile de studenți și manipulează statusul lor.
*   **Logică funcțională complexă**:
    *   Fiecare clasă are metode specifice (ex: `Student.calculareMediaPonderata()`, `ManagerAcademic.verificareCrediteTrecereAn()`), respectând încapsularea și nefiind limitate la simple operații getter/setter.

## 3. Diagrama de Activitate (Activity Diagram)
Detaliază logica complexă a operațiunii de „Verificare a creditelor pentru trecerea în anul următor”.
*   **Punct de start**: Declanșarea operațiunii de către `ManagerAcademic`.
*   **Procesare iterațională**: Începe o buclă `for-each` ce trece prin toți studenții din sistem.
*   **Acțiune internă**: Calculul sumei creditelor cursurilor promovate (unde nota medie a cursului este >= 5).
*   **Punct de decizie (Decision node) 1**: Total credite >= 45?
    *   *Da*: Se trece la acțiunea `Promovare an` (incrementarea anului de studiu).
    *   *Nu*: Se continuă cu verificarea secundară.
*   **Punct de decizie (Decision node) 2**: Total credite >= 30?
    *   *Da*: Se trece la acțiunea `Setare stare Repetent`.
    *   *Nu*: Se trece la acțiunea `Setare stare Exmatriculat`.
*   **Punct final**: Actualizarea bazei de date (în contextul aplicației, actualizarea stării obiectelor din memorie).

## 4. Diagrama de Stare (State Diagram)
Reprezintă ciclul de viață al unui obiect de tip `Curs`:
1.  **Nefinalizat / Nou**: Cursul tocmai a fost instanțiat. Este în curs de completare cu module.
2.  **În așteptare**: Cursul a fost propus și așteaptă decizia de aprobare din partea administratorului.
3.  **Activ**: Cursul a fost aprobat, fiind integrat în planul de învățământ, iar studenții se pot înscrie și pot primi note.
4.  **Încheiat**: Semestrul a luat sfârșit, situația este încheiată, iar cursul devine istoric (readonly).
