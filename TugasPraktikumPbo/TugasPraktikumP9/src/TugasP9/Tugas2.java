package TugasP9;

class Bentuk {
    protected double alas;
    protected double tinggi;

    public Bentuk(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
}

class Segitiga extends Bentuk {
    public Segitiga(double alas, double tinggi) {
        super(alas, tinggi);
    }

    public double hitungLuas() {
        return 0.5 * alas * tinggi;
    }
}

public class Tugas2 {
    public static void main(String[] args) {
        Segitiga s = new Segitiga(10, 6);
        System.out.println("Alas   : 10");
        System.out.println("Tinggi : 6");
        System.out.println("Luas segitiga = " + s.hitungLuas());
    }
}