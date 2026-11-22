package pertemuann7;

import java.util.Scanner;

public class Nomor2 {
    double hitungKelilingPersegiPanjang(double panjang, double lebar) {
        double hasil = 2 * (panjang + lebar);
        return hasil;
    }

    public void jalankan(Scanner s) {
        System.out.print("Masukkan nilai panjang: ");
        double panjang = s.nextDouble();

        System.out.print("Masukkan nilai lebar: ");
        double lebar = s.nextDouble();
        s.nextLine();

        double keliling = hitungKelilingPersegiPanjang(panjang, lebar);
        System.out.println("Keliling persegi panjang adalah: " + keliling);
    }

    void run() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}
