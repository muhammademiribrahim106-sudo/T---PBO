package pratikump6;

import java.util.Scanner;

public class Soal2 {
    public void jalankan(Scanner s) {
        String[] mobil = {"Tesla", "Suzuki", "Civic", "Mazda", "BMW"};

        System.out.println("=== DATA MOBIL ===");
        for (int i = 0; i < mobil.length; i++) {
            System.out.println("Indeks " + i + ": " + mobil[i]);
        }

        System.out.print("\nMasukkan Nama Mobil Pengganti Suzuki: ");
        String pengganti = s.next();

        mobil[1] = pengganti;

        System.out.println("\n=== HASIL PERUBAHAN ===");
        System.out.println("Nilai Indeks 1: " + mobil[1]);
    }
    void run() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
