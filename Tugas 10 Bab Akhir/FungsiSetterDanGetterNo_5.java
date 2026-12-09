package pertemuan10;
class IndukSetterDanGetter5 {
    protected String atributInduk;
    public void setAtributInduk(String atributInduk) {
        this.atributInduk = atributInduk;
    }
    public String getAtributInduk() {
        return atributInduk;
    }
    public String getInfo() {
        return "Induk: " + atributInduk;
    }
}

class AnakSetterDanGetter5 extends IndukSetterDanGetter5 {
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

public class FungsiSetterDanGetterNo_5 {
}