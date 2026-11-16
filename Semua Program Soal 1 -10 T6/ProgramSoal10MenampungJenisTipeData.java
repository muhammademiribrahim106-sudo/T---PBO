package pratikump6;

public class Soal10MenampungJenisTipeData {

    public void run() {
        Object[] data = {19, 0.2, 'C', "Java", true};

        System.out.println("Data Array (Menampung Berbagai Jenis Tipe Data):");

        for (int i = 0; i < data.length; i++) {
            System.out.println("Indeks " + i + ": " + data[i] + " (Tipe: " + data[i].getClass().getSimpleName() + ")");
        }
    }

    public static void main(String[] args) {
        Soal10MenampungJenisTipeData soal10 = new Soal10MenampungJenisTipeData();
        soal10.run();
    }
}