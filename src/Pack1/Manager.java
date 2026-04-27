package Pack1;

public class Manager extends Angajat {


    private double bonusEchipa;

    public Manager(String nume, double salariuBaza, double bonusEchipa) {
        super(nume, salariuBaza);
        this.bonusEchipa = bonusEchipa;
    }

    @Override
    public double calculeazaSalariu() {
        return getSalariuBaza() + bonusEchipa;
    }

}
