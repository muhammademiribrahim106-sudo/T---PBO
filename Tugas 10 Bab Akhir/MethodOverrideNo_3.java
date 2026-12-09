package pertemuan10;

class IndukMethodOverride3 {
    public String atributInduk = "Nilai Induk";

    public String getInfo() {
        return "Induk: " + atributInduk;
    }
}

class AnakMethodOverride3 extends IndukMethodOverride3 {
    public String atributAnak = "Nilai Anak";

    @Override
    public String getInfo() {
        return "Superclass: " + atributInduk + ", Subclass: " + atributAnak;
    }
}

public class MethodOverrideNo_3 {
    
}
