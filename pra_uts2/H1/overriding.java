package H1;

class bentuk{
    void gambar(){
        System.out.println("Menggambar bentuk");
    }
}

class segitiga extends bentuk{
    @Override
    void gambar() {
        System.out.println("Menggambar Segitiga");
    }
}

class persegi extends bentuk {
    @Override
    void gambar(){
        System.out.println("Menggambar Persegi");
    }
}