package petemuan8;

//Nomor 6.
class Nilai {
    private double[] daftarNilai;
    private double rataRata;

    public Nilai(double[] daftarNilai) {
        this.daftarNilai = daftarNilai;
    }

    public Nilai(double rataRata) {
        this.rataRata = rataRata;
    }

    public Nilai HitungRataRata() {
        double total = 0;
        for (double n : daftarNilai) {
            total += n;
        }
        double hasil = total / daftarNilai.length;
        return new Nilai(hasil);
    }

    public double getRataRata() {
        return rataRata;
    }
}



