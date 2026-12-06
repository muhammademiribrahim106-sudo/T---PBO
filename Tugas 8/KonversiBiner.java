package petemuan8;

import java.util.Scanner;

//Nomor 3.
public class KonversiBiner {
    public static void tampilBiner(int n) {
        if (n == 0) {
            System.out.print("0");
            return;
        }
        System.out.print(Integer.toBinaryString(n));
    }
}

