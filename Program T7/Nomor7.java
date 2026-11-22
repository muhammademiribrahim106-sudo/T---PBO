package pertemuann7;

class MahasiswaUnsur {
    String nama;
    String npm;
    String kelas;

    public MahasiswaUnsur
        (String nama, String npm, String kelas) {
        this.nama = nama;   
        this.npm = npm;     
        this.kelas = kelas; 
    }

    public void cetakData() {
        System.out.println("Nama  : " + this.nama);
        System.out.println("NPM   : " + this.npm);
        System.out.println("Kelas : " + this.kelas);
    }
}

public class Nomor7 {
    public static void main(String[] args) {
        MahasiswaUnsur mhs = new MahasiswaUnsur
        ("Muhammad Emir Ibrahim", "55201278", "IF C 25");
        mhs.cetakData();
    }

    void run() {
        throw new UnsupportedOperationException("Not supported yet.");
    }
}

