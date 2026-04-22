package H2;

public class Main {
    public static void main(String[] args){
        Hitung hitung = new Hitung();

        System.out.println("Pertambahan 2 int : " + hitung.tambah(2, 3));
        System.out.println("Pertambahan 2 double : " + hitung.tambah(2.2, 3.4));
        System.out.println("Pertambahan 3 int : " + hitung.tambah(2, 4, 5));
    }
    
}
