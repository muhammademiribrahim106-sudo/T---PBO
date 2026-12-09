package pertemuan9;

class Hewan {
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan.");
    }
}

class Kucing extends Hewan {

    String nama;
    String display() {
        return nama;
    }

    @Override
    void makan() {
        System.out.println(nama + " sedang makan ikan.");
    }
}

public class No_4KelasSubclasHewan {
}