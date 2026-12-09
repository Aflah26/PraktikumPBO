package TugasP9;


class Hewan {
    protected String jenis;
    protected String contoh;

    public Hewan(String jenis, String contoh) {
        this.jenis = jenis;
        this.contoh = contoh;
    }

    public void tampilJenis() {
        System.out.println("- " + jenis);
    }

    public void tampilContoh() {
        System.out.println("- " + jenis + ": " + contoh);
    }
}

class HewanBerkakiDua extends Hewan {
    public HewanBerkakiDua() {
        super("hewan berkaki dua", "kangguru, ayam, bebek");
    }
}

class HewanBerkakiEnam extends Hewan {
    public HewanBerkakiEnam() {
        super("hewan berkaki enam", "capung, nyamuk, kupu-kupu");
    }
}

class HewanBerkakiEmpat extends Hewan {
    public HewanBerkakiEmpat() {
        super("hewan berkaki empat", "kucing, anjing, kuda");
    }
}

class HewanBerkakiDelapan extends Hewan {
    public HewanBerkakiDelapan() {
        super("hewan berkaki delapan", "kepiting, belalang, laba-laba");
    }
}

public class Tugas1 {
    public static void main(String[] args) {
        Hewan[] daftar = {
            new HewanBerkakiDua(),
            new HewanBerkakiEnam(),
            new HewanBerkakiEmpat(),
            new HewanBerkakiDelapan()
        };

        System.out.println("Macam-macam hewan:");
        for (Hewan h : daftar) h.tampilJenis();

        System.out.println("Contoh hewan:");
        for (Hewan h : daftar) h.tampilContoh();
    }
}