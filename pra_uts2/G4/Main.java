package G4;

public class Main {
    public static void main(String[] args){
        hewan suara1 = new hewan();
        hewan suara2 = new herbivora();
        hewan suara3 = new Karnivora();
        hewan suara4 = new kelinci();

        suara1.suara();
        suara2.suara();
        suara3.suara();
        suara4.suara();
    }
}
