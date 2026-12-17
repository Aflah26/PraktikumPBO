package TugasP10;

interface Universitas {
    void tampilkanData();
}

class DataUniversitas implements Universitas {
    @Override
    public void tampilkanData() {
        System.out.println("        Data Universitas Cianjur");
        System.out.println("Nama Universitas : Universitas Suryakancana");
        System.out.println("Alamat           : Pasir Gede");
        System.out.println("Telepon          : 08123-3210-3123");
        System.out.println("Provinsi         : Jawa Barat");
        System.out.println("Negara           : Indonesia");
    }
}

public class Tugas2 {
    public static void main(String[] args) {
        Universitas u = new DataUniversitas();
        u.tampilkanData();
    }
}
