import Pack1.Angajat;
import Pack1.Manager;
import Pack1.Programator;

public class Ex13 {

    public static void main(String[] args) {

        Angajat a1 = new Programator("Mikea", 2500, 3);
        Angajat a2 = new Manager("Mihai", 4000, 2000);

        a1.afisare();
        System.out.println("----------------");
        a2.afisare();
    }
}
