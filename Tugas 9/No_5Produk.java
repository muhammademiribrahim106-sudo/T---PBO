package pertemuan9;

class Produk {
    String judul;
    String penulis;

    Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Komik extends Produk {
    int jumlahHalaman;

    Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    String getInfoProduk() {
        return "[Komik] " + super.getInfoProduk() + ", Jumlah Halaman: " + jumlahHalaman;
    }
}

class Games extends Produk {
    int waktuMain;

    Games(String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = 0;
    }

    Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    String getInfoProduk() {
        if (waktuMain > 0) {
            return "[Games] " + super.getInfoProduk() + ", Waktu Main: " + waktuMain + " jam";
        }
        return "[Games] " + super.getInfoProduk();
    }
}

public class No_5Produk {
}