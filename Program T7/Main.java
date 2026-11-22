package pertemuann7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Nomor1 n1 = new Nomor1();
        Nomor2 n2 = new Nomor2();
        Nomor3 n3 = new Nomor3();
        Nomor4 n4 = new Nomor4();
        Nomor5 n5 = new Nomor5();
        Nomor6 n6 = new Nomor6();
        Nomor7 n7 = new Nomor7();
        
        Scanner input = new Scanner(System.in);
        String pilihan;

        do {
            System.out.println("==================================================");
            System.out.println(" PILIH PERTANYAAN ATAU PROGRAM DARI NOMOR 1 - 7");
            System.out.println("==================================================");
            System.out.println("  Nomor 1 = Kelas Dan Objek ");
            System.out.println("  Nomor 2 = Keliling Segi Panjang ");
            System.out.println("  Nomor 3 = Tebak Bulan dan Tanggal Lahir ");
            System.out.println("  Nomor 4 = Sumpah Pemuda ");
            System.out.println("  Nomor 5 = Method Rekursif ");
            System.out.println("  Nomor 6 = Civitas Akademika ");
            System.out.println("  Penggunaan This 7 = Penggunaan This ");
            System.out.println("  Pilih Nomor : ");
            System.out.println("--------------------------------------------------");

            System.out.print("Pilih (0-7): ");
            pilihan = input.nextLine().trim();
            System.out.println();

            switch (pilihan) {
                case "1"  -> n1.run();
                case "2"  -> n2.run();
                case "3"  -> n3.run();
                case "4"  -> n4.run();
                case "5"  -> n5.run();
                case "6"  -> n6.run();
                case "7"  -> n7.run();
                case "0"  -> System.out.println("Program selesai.");
                default   -> System.out.println("Pilihan tidak valid, masukkan angka 0 sampai 6.");
            }
            System.out.println();

        } while (!pilihan.equals("0"));
    }
}

