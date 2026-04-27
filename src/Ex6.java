public class Ex6 {
    public static void main(String[] args) {

        String propozitie = "In fiecare zi merg alerg 15-20 km";

        int primaAparitie = propozitie.indexOf('a');
        int ultimaAparitie = propozitie.lastIndexOf('a');

        if (primaAparitie != -1) {
            System.out.println("Prima aparitie a literei 'a': " + primaAparitie);
            System.out.println("Ultima aparitie a literei 'a': " + ultimaAparitie);
        } else {
            System.out.println("Litera 'a' nu exista in propozitie.");
        }
    }
}
