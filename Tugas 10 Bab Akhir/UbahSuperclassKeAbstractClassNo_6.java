package pertemuan10;
abstract class IndukSuperclassKeAbstractClass6 {
    protected String atributInduk;
    public void setAtributInduk(String atributInduk) {
        this.atributInduk = atributInduk;
    }
    public String getAtributInduk() {
        return atributInduk;
    }
    public abstract String getInfo();
}

class AnakSuperclassKeAbstractClass6 extends IndukSuperclassKeAbstractClass6 {
    private String atributAnak;
    public void setAtributAnak(String atributAnak) {
        this.atributAnak = atributAnak;
    }
    public String getAtributAnak() {
        return atributAnak;
    }
    @Override
    public String getInfo() {
        return "Superclass: " + getAtributInduk() + ", Subclass: " + atributAnak;
    }
}

public class UbahSuperclassKeAbstractClassNo_6 {
}
