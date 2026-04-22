package G4;
class hewan {
    void suara(){
        System.out.println("suara hewan");
    }
}

class herbivora extends hewan {
    void suara(){
        System.out.println("Suara Herbivora");
    }
}

class Karnivora extends hewan {
    void suara(){
        System.out.println("Suara Karnivora");
    }
}

class kelinci extends herbivora {
    void suara(){
        System.out.println("Suara Kelini");
    }
}
