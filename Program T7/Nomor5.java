package pertemuann7;

import java.util.Scanner;

public class Nomor5 {
    void hitung(int n) {
        System.out.println(n);
        if (n > 1) {
            hitung(n - 1);
        }
    }
    public void jalankan(Scanner s) {
        System.out.print("Masukkan Angka: ");
        int n = s.nextInt();
        if (n > 0) {
            hitung(n);
        } else {
            System.out.println("Angka harus lebih dari 0");
        }
    }

    void run() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}
