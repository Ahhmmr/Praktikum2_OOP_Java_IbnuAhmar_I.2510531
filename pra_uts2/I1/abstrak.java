package I1;

abstract class MakhlukHidup {
    abstract void bernapas();
}

class manusia extends MakhlukHidup{
    void bernapas(){
        System.out.println("Manusia bernapas menggunakan paru-paru");
    }
}

class Hewan extends MakhlukHidup{
    void bernapas(){
        System.out.println("Hewan bernapas menggunakan beberapa cara");
    }
}