package Pack1;

public class Angajat {

    private String nume;
    private double salariuBaza;

    public Angajat(String nume, double salariuBaza) {
        this.nume = nume;
        this.salariuBaza = salariuBaza;
    }

    public String getNume() {
        return nume;
    }

    public double getSalariuBaza() {
        return salariuBaza;
    }

    public abstract double calculeazaSalariu();

    public void afisare() {
        System.out.println("Angajat: " + nume);
        System.out.println("Salariu total: " + calculeazaSalariu());
    }
}
