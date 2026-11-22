package pertemuann7;

import java.util.Scanner;

public class Nomor1 {
    String toko;
    int diamond;

    void tampil() {
        System.out.println("Toko: " + toko);
        System.out.println("Diamond: " + diamond);
    }

    public void jalankan(Scanner s) {
        System.out.print("Masukkan Nama Toko: ");
        toko = s.nextLine();
        System.out.print("Masukkan Jumlah Diamond: ");
        diamond = s.nextInt();
        System.out.println("===DATA OBJEK===");
        tampil();
    }

    void run() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
