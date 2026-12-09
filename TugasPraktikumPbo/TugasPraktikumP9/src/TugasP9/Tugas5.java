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
    public Komik(String judul, String penulis) {
        super(judul, penulis);
    }

    public void getInfoProduk() {
        System.out.println("Komik -> Judul: " + judul + ", Penulis: " + penulis);
    }
}

class Games extends Produk {
    public Games(String judul, String penulis) {
        super(judul, penulis);
    }

    public void getInfoProduk() {
        System.out.println("Games -> Judul: " + judul + ", Penulis: " + penulis);
    }
}

public class Tugas5 {
    public static void main(String[] args) {
        Komik komik = new Komik("Mushoku Tensei", "Rifujin na Magannos");
        Games games = new Games("Epep", "Garena");

        komik.getInfoProduk();
        games.getInfoProduk();
    }
}