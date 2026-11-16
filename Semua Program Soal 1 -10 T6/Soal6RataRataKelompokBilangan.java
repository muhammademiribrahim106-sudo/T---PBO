package pratikump6;

import java.util.Scanner;

public class Soal6RataRataKelompokBilangan {
    public static void main(String[] args) {

        try (Scanner input = new Scanner(System.in)) {
            System.out.print("Masukkan jumlah bilangan: ");
            int jumlah = input.nextInt();
            
            int[] angka = new int[jumlah];
            
            int total = 0;
            
            for (int i = 0; i < jumlah; i++) {
                System.out.print("Masukkan bilangan ke-" + (i + 1) + ": ");
                angka[i] = input.nextInt();
                
                total += angka[i];
            }
            
            double rata = (double) total / jumlah;
            
            System.out.println("\nJumlah seluruh bilangan: " + total);
            System.out.println("Nilai rata-rata: " + rata);
        }
    }
    void run() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
