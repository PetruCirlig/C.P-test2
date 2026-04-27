package Mostenire;

public class Student extends Persoana {


private String facultate;

   public Student(String nume, int varsta, String facultate) {
    super(nume, varsta);
    this.facultate = facultate;
  }

   public void afisareStudent() {
    System.out.println(getNume() + " studiază la " + facultate);

   }


}
