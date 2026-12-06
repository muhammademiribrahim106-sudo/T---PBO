package petemuan8;

import java.util.Scanner;

// Nomor 1. 
public class NilaiFaktorial {

    public static long hitung(int n) {
        long hasil = 1;
        for (int i = 2; i <= n; i++) {
            hasil *= i;
        }
        return hasil;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan bilangan bulat (>= 0): ");
        int n = input.nextInt();

        System.out.println("Hasil " + n + "! = " + hitung(n));
    }
}
