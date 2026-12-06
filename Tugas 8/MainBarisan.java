package petemuan8;
class Angka {
    int nilai;
    public Angka(int nilai) {
        this.nilai = nilai;
    }
}

class Barisan {
    public void langkahBerikutnya(Angka a) {
        a.nilai = a.nilai * 2;
    }
}

//Nomor 7.
public class MainBarisan {
    public static void main(String[] args) {
        Angka angka = new Angka(6);
        Barisan b = new Barisan();

        System.out.print("{");
        for (int i = 0; i < 5; i++) {
            System.out.print(angka.nilai);
            if (i < 4) System.out.print(", ");
            b.langkahBerikutnya(angka);
        }
        System.out.println("}");
    }
}

