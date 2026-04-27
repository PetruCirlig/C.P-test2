package Mostenire;

public class Persoana {
    private String nume;
    private int varsta;

    public Persoana(String nume, int varsta) {
        this.nume = nume;
        this.varsta = varsta;
    }

    public String getNume() {
        return nume;
    }

    public int getVarsta() {
        return varsta;
    }

    public void setVarsta(int varsta) {
        if (varsta > 0) {
            this.varsta = varsta;
        }
    }

    public void afisare() {
        System.out.println(nume + " are " + varsta + " ani.");
    }
}
