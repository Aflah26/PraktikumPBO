package TugasP9;

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }
}

class Komik extends Produk {
    protected int jumlahHalaman;

    public Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    public void getInfoProduk() {
        System.out.println("Komik -> Judul: " + judul + ", Penulis: " + penulis
                + ", Jumlah halaman: " + jumlahHalaman);
    }
}

class Games extends Produk {
    protected int waktuMain;

    public Games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    public void getInfoProduk() {
        System.out.println("Games -> Judul: " + judul + ", Penulis: " + penulis
                + ", Waktu main: " + waktuMain + " jam");
    }
}

public class Tugas6 {
    public static void main(String[] args) {
        Komik komik = new Komik(200, "Black Clover", "Yuki Tabata");
        Games games = new Games(50, "Emel", "Moonton");

        komik.getInfoProduk();
        games.getInfoProduk();
    }
}