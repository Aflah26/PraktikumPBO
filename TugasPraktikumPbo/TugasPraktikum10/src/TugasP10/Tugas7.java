package TugasP10;

class Kendaraan {
    public String model;

    public void informasi() {
        System.out.println("Model : " + model);
    }
}

class Mobil extends Kendaraan {
    public String nama, jenis;

    @Override
    public void informasi() {
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}

class Pesawat extends Kendaraan {
    public String nama, jenis;

    @Override
    public void informasi() {
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}

class KapalLaut extends Kendaraan {
    public String nama, jenis;

    @Override
    public void informasi() {
        super.informasi();
        System.out.println("Nama  : " + nama);
        System.out.println("Jenis : " + jenis);
        System.out.println();
    }
}

public class Tugas7 {
    public Tugas7() {
        Mobil mobil = new Mobil();
        mobil.model = "Darat";
        mobil.nama = "Toyota Avanza";
        mobil.jenis = "MPV";
        mobil.informasi();

        Pesawat pesawat = new Pesawat();
        pesawat.model = "Udara";
        pesawat.nama = "Boeing 737";
        pesawat.jenis = "Penumpang";
        pesawat.informasi();

        KapalLaut kapal = new KapalLaut();
        kapal.model = "Laut";
        kapal.nama = "KM Kelud";
        kapal.jenis = "Kapal Penumpang";
        kapal.informasi();
    }

    public static void main(String[] args) {
        new Tugas7();
    }
}
