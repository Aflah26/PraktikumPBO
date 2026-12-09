package TugasP9;


class Hewan1 {
    String nama;

    void makan() {
        System.out.println(nama + " sedang makan");
    }
}

class Kucing1 extends Hewan1 {
    void display() {
        System.out.println("Nama hewan: " + nama);
    }
}

public class Tugas4 {
    public static void main(String[] args) {
        Kucing1 k = new Kucing1();
        k.nama = "Reyniota";
        k.display();
        k.makan();
    }
}