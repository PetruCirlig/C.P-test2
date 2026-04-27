public class Ex9 {

    public static int calculeazaPerimetru(int latura) {
        return 4 * latura;
    }

    public static void main(String[] args) {
        int latura = 8;
        int perimetru = calculeazaPerimetru(latura);

        System.out.println("Perimetrul patrulaterului este: " + perimetru + " cm");
    }
}
