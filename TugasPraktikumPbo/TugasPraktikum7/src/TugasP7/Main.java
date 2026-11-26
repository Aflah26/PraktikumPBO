package TugasP7;

/*
 Mekanisme kelas menjadi sebuah objek
Penjelasan:
- Class adalah cetakan atau rancangan untuk membuat objek.
- Object adalah hasil nyata dari sebuah class.
- Atribut merupakan data yang dimiliki objek.
- Method merupakan fungsi atau perilaku yang dimiliki objek.
- Objek dibuat menggunakan kata kunci new.
*/
// Contoh Program
class Mobil {
    String merk;
    String warna;

    void tampilkanData() {
        System.out.println("Merk Mobil: " + merk);
        System.out.println("Warna Mobil: " + warna);
    }
}

public class Main {
    public static void main(String[] args) {

        Mobil mobil1 = new Mobil();

        mobil1.merk = "Toyota";
        mobil1.warna = "Hitam";

        mobil1.tampilkanData();
    }
}