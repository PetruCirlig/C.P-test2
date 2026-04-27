public class Ex5 {
    public static void main(String[] args) {


        int[] numere = {1, 2, 3, 4, 5};
        int suma = 0;

        for (int i = 0; i < numere.length; i++) {
            suma += numere[i];
        }

        System.out.println("Suma elementelor este: " + suma);
    }
}
