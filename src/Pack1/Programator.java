package Pack1;

public class Programator extends Angajat {

    private int bonusProiecte;

    public Programator(String nume, double salariuBaza, int bonusProiecte) {
        super(nume, salariuBaza);
        this.bonusProiecte = bonusProiecte;
    }

    @Override
    public double calculeazaSalariu() {
        return getSalariuBaza() + (bonusProiecte * 1000);
    }
}
