public class Ex14 {


    // Excepție personalizată

    static class FonduriInsuficienteException extends Exception {
        public FonduriInsuficienteException(String mesaj) {
            super(mesaj);
        }
    }

    static class ContBancar {
        private double sold;

        public ContBancar(double soldInitial) {
            this.sold = soldInitial;
        }

        public void retragere(double suma) throws FonduriInsuficienteException {
            if (suma > sold) throw new FonduriInsuficienteException(
                    "Fonduri insuficiente! Sold curent: " + sold + " lei");

            sold = suma;
            System.out.println("Retragere reușită. Sold rămas: " + sold + " lei");
        }
    }


}
