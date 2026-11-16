package pratikump6;

import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen array: ");
        int n = input.nextInt();

        int[] angka = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan angka indeks " + i + ": ");
            angka[i] = input.nextInt();
        }

        int terbesar = angka[0];
        int terkecil = angka[0];

        int indeksBesar = 0;
        int indeksKecil = 0;

        int total = 0;
        int ganjil = 0;
        int genap = 0;

        for (int i = 0; i < n; i++) {

            if (angka[i] > terbesar) {
                terbesar = angka[i];
                indeksBesar = i;
            }

            if (angka[i] < terkecil) {
                terkecil = angka[i];
                indeksKecil = i;
            }

            total += angka[i];

            if (i % 2 == 1) {
                ganjil += angka[i];
            } else {
                genap += angka[i];
            }
        }

        System.out.println("\nNilai terbesar: " + terbesar);
        System.out.println("Indeks terbesar: " + indeksBesar);

        System.out.println("Nilai terkecil: " + terkecil);
        System.out.println("Indeks terkecil: " + indeksKecil);

        System.out.println("Jumlah semua elemen: " + total);

        double rata = (double) total / n;
        System.out.println("Nilai rata-rata: " + rata);

        System.out.println("Jumlah indeks ganjil: " + ganjil);
        System.out.println("Jumlah indeks genap: " + genap);

        if (ganjil % 2 == 0) {
            System.out.println("Hasil indeks ganjil bernilai Genap");
        } else {
            System.out.println("Hasil indeks ganjil bernilai Ganjil");
        }

        if (genap % 2 == 0) {
            System.out.println("Hasil indeks genap bernilai Genap");
        } else {
            System.out.println("Hasil indeks genap bernilai Ganjil");
        }

        // Mengurutkan array dari kecil ke besar
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {

                if (angka[j] > angka[j + 1]) {
                    int sementara = angka[j];
                    angka[j] = angka[j + 1];
                    angka[j + 1] = sementara;
                }
            }
        }

        System.out.print("Array setelah diurutkan: ");

        for (int i = 0; i < n; i++) {
            System.out.print(angka[i] + " ");
        }

        input.close();
    }
    void run() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
