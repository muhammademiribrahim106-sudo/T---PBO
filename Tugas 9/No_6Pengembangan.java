package pertemuan9;

class BangunDatar {
    protected double alas;
    protected double tinggi;

    protected void setUkuran(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class Segitiga extends BangunDatar {
    protected double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class LuasSegitiga {
}