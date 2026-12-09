package pertemuan10;
class Kendaraan {
    protected String model;
    public Kendaraan(String model) {
        this.model = model;
    }
    public void informasi() {
        System.out.println("Model : " + model);
    }
}

class Mobil extends Kendaraan {
    private String nama;
    private String jenis;
    public Mobil(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    @Override
    public void informasi() {
        System.out.println("Mobil -> Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

class Pesawat extends Kendaraan {
    private String nama;
    private String jenis;
    public Pesawat(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    @Override
    public void informasi() {
        System.out.println("Pesawat -> Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

class KapalLaut extends Kendaraan {
    private String nama;
    private String jenis;
    public KapalLaut(String model, String nama, String jenis) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    @Override
    public void informasi() {
        System.out.println("Kapal Laut -> Nama: " + nama + ", Jenis: " + jenis + ", Model: " + model);
    }
}

public class KendaraanNo_7 {    
}
