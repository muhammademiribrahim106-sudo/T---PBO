package pertemuan10;

class IndukPropertiSuperclass4 {
    protected String atributInduk = "Nilai Induk Protected";

    public String getInfo() {
        return "Induk: " + atributInduk;
    }
}

class AnakPropertiSuperclass4 extends IndukPropertiSuperclass4 {
    private String atributAnak = "Nilai Anak";

    @Override
    public String getInfo() {
        return "Superclass: " + atributInduk + ", Subclass: " + atributAnak;
    }
}

public class PropertiSuperclassNo_4 {
    
}
