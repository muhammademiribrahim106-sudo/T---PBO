package petemuan8;

//nomor 4.
public class Kasir {
    private double totalHarga;

    public Kasir(double harga) {
        this.totalHarga = harga;
    }

    public Kasir(double harga, int jumlah) {
        this.totalHarga = harga * jumlah;
    }

    public Kasir(double harga, int jumlah, double diskon) {
        double subtotal = harga * jumlah;
        this.totalHarga = subtotal - (subtotal * (diskon / 100.0));
    }

    public double getTotalHarga() {
        return totalHarga;
    }
}