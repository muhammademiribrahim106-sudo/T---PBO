package petemuan8;

public class Main {

    public static void main(String[] args) {
        
        // 1. Faktorial
        int nFaktorial = 5;
        System.out.println("=== Nomor 1: Faktorial ===");
        System.out.println("Hasil " + nFaktorial + "! = " + 
        NilaiFaktorial.hitung(nFaktorial));

        // 2. Berpangkat
        int basis = 2;
        int eksponen = 4;
        System.out.println("\n=== Nomor 2: Berpangkat ===");
        System.out.println("Hasil " + basis + "^" + eksponen + " = " + 
        Berpangkat.hitung(basis, eksponen));

        // 3. Konversi Biner
        int angkaBiner = 13;
        System.out.println("\n=== Nomor 3: Konversi Biner ===");
        System.out.print("Biner dari " + angkaBiner + " = ");
        KonversiBiner.tampilBiner(angkaBiner);
        System.out.println();

        // 4. Kasir (Overload Constructor)
        double harga = 15000;
        int jumlah = 3;
        double diskon = 10;
        Kasir k1 = new Kasir(harga);
        Kasir k2 = new Kasir(harga, jumlah);
        Kasir k3 = new Kasir(harga, jumlah, diskon);
        System.out.println("\n=== Nomor 4: Kasir ===");
        System.out.println("1 parameter : Rp " + k1.getTotalHarga());
        System.out.println("2 parameter : Rp " + k2.getTotalHarga());
        System.out.println("3 parameter : Rp " + k3.getTotalHarga());

        // 5. Luas Bidang Hitam (Objek sebagai Parameter)
        PersegiPanjang luar = new PersegiPanjang(10, 5);
        PersegiPanjang dalam = new PersegiPanjang(8, 4);
        KalkulatorBidang kalkulator = new KalkulatorBidang();
        System.out.println("\n=== Nomor 5: Luas Bidang Hitam ===");
        System.out.println("Luas bidang hitam = " + 
        kalkulator.hitungLuasHitam(luar, dalam));

        // 6. Rata-Rata Nilai (Objek sebagai Nilai Kembali)
        double[] dataNilai = {80, 85, 90, 75, 95};
        Nilai kumpulanNilai = new Nilai(dataNilai);
        Nilai hasilRata = kumpulanNilai.HitungRataRata();
        System.out.println("\n=== Nomor 6: Rata-Rata Nilai ===");
        System.out.println("Rata-rata nilai = " + hasilRata.getRataRata());

        // 7. Barisan Angka (Pass-by-Reference / Perubahan via Objek)
        Angka angka = new Angka(6);
        Barisan barisan = new Barisan();
        System.out.println("\n=== Nomor 7: Barisan Angka ===");
        System.out.print("{");
        for (int i = 0; i < 5; i++) {
            System.out.print(angka.nilai);
            if (i < 4) {
                System.out.print(", ");
            }
            barisan.langkahBerikutnya(angka);
        }
        System.out.println("}");
    }
}
