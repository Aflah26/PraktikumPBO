package TugasP10;

class Manusia {
    protected String nama;
    protected int umur;

    Manusia(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    public String getNama() {
        return nama;
    }
    public void setNama(String nama) {
        this.nama = nama;
    }
    public int getUmur() {
        return umur;
    }
    public void setUmur(int umur) {
        this.umur = umur;
    }

    String info() {
        return "Nama: " + nama + ", Umur: " + umur;
    }
}

class Mahasiswa extends Manusia {
    String nim;

    Mahasiswa(String nama, int umur, String nim) {
        super(nama, umur);
        this.nim = nim;
    }

    @Override
    String info() {
        return "Nama: " + nama + ", Umur: " + umur + ", Nim: " + nim;
    }
}

class Dosen extends Manusia {
    String nidn;

    Dosen(String nama, int umur, String nidn) {
        super(nama, umur);
        this.nidn = nidn;
    }

    @Override
    String info() {
        return "Nama: " + nama + ", Umur: " + umur + ", Nidn: " + nidn;
    }
}

public class Tugas5 {
    public static void main(String[] args) {
        Mahasiswa m = new Mahasiswa("Arif", 20, "12345");
        Dosen d = new Dosen("Budi", 40, "98765");
        System.out.println(m.info());
        System.out.println(d.info());
        m.setNama("Arif Firdaus");
        m.setUmur(21);
        System.out.println("Setelah diubah: " + m.getNama() + ", " + m.getUmur());
        System.out.println(m.info());
    }
}
