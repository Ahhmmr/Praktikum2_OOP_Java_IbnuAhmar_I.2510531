package I2;

abstract class kendaraan {
    abstract void bergerak();
}

class mobil extends kendaraan{
    void bergerak(){
        System.out.println("Mobil bergerak menggunakan empat roda");
    }
}

class sepeda extends kendaraan{
    void bergerak(){
        System.out.println("Sepeda bergerak menggunakan dua roda");
}
}