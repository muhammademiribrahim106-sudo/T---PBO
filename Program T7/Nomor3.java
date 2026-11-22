package pertemuann7;

import java.util.Scanner;

class TebakLahir {
    int hitungKodeLahir(int bulan, int tanggal) {
        int langkah1 = bulan * 2;
        int langkah2 = langkah1 + 5;
        int langkah3 = langkah2 * 50;
        int langkah4 = langkah3 + tanggal;
        return langkah4 - 250;
    }
}

public class Nomor3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        TebakLahir trik = new TebakLahir();

        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir (1-31): ");
        int tanggal = input.nextInt();

        int hasil = trik.hitungKodeLahir(bulan, tanggal);
        System.out.println("Hasil akhir = " + hasil);

        input.close();
    }

    void run() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}