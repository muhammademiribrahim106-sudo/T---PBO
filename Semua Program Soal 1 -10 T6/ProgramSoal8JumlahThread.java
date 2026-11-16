package pratikump6;

public class Soal8JumlahThread extends Thread {
    int nomor;
    public Soal8JumlahThread() {
    }

    public Soal8JumlahThread(int nomor) {
        this.nomor = nomor;
    }

    public void run() {
        System.out.println("Thread Anak ke-" + nomor + " Berjalan");
    }

    public void jalankan(Scanner s) {
        System.out.println("=== MEMBUAT BANYAK THREAD ===");
        System.out.print("Masukkan Jumlah Thread Anak: ");
        int jumlah = s.nextInt();

        System.out.println("Thread Utama Berjalan");

        for (int i = 1; i <= jumlah; i++) {
            Nomor8 anak = new Nomor8(i);
            anak.start();
        }
    }
}
