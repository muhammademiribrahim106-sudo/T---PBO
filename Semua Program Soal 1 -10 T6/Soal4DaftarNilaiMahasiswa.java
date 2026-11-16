package pratikump6;

import java.util.Scanner;

public class Soal4DaftarNilaiMahasiswa {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah mahasiswa: ");
        int jumlah = input.nextInt();

        String[] nama = new String[jumlah];
        int[] nilai = new int[jumlah];
        String[] status = new String[jumlah];

        for (int i = 0; i < jumlah; i++) {

            System.out.println("\nMahasiswa ke-" + (i + 1));

            System.out.print("Nama: ");
            nama[i] = input.nextLine();

            if (nama[i].isEmpty()) {
                nama[i] = input.nextLine();
            }

            System.out.print("Nilai: ");
            nilai[i] = input.nextInt();

            if (nilai[i] > 50) {
                status[i] = "Lulus";
            } else {
                status[i] = "Tidak Lulus";
            }
        }

        System.out.println("\n========== Daftar Nilai Mahasiswa ==========");
        System.out.printf("%-5s %-20s %-10s %-15s%n",
                "No", "Nama", "Nilai", "Status");

        for (int i = 0; i < jumlah; i++) {
            System.out.printf("%-5d %-20s %-10d %-15s%n",
                    (i + 1), nama[i], nilai[i], status[i]);
        }

        input.close();
    }
    void run() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
