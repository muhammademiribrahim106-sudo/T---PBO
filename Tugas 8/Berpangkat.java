package petemuan8;

import java.util.Scanner;

//Nomor 2.
public class Berpangkat {
    public static long hitung(int basis, int eksponen) {
        long hasil = 1;
        for (int i = 0; i < eksponen; i++) {
            hasil *= basis;
        }
        return hasil;
    }
}

