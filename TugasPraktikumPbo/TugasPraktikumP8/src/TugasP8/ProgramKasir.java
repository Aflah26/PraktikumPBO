package TugasP8;


import java.util.Scanner;

class Kasir {
    double harga;
    int jumlah;
    double diskon;

    
    Kasir(double harga) {
        this.harga = harga;
        this.jumlah = 1;
        this.diskon = 0;
    }

    
    Kasir(double harga, int jumlah) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = 0;
    }

    
    Kasir(double harga, int jumlah, double diskon) {
        this.harga = harga;
        this.jumlah = jumlah;
        this.diskon = diskon;
    }

    double hitungTotal() {
        double total = harga * jumlah;
        return total - (total * diskon / 100);
    }

    void tampilkan() {
        System.out.println("Harga Barang : " + harga);
        System.out.println("Jumlah Barang: " + jumlah);
        System.out.println("Diskon       : " + diskon + "%");
        System.out.println("Total Harga  : " + hitungTotal());
    }
}

public class ProgramKasir {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM KASIR ===");
        System.out.println("1. Input harga saja");
        System.out.println("2. Input harga dan jumlah");
        System.out.println("3. Input semua data");

        System.out.print("Pilih menu: ");
        int pilihan = input.nextInt();

        Kasir k;

        switch (pilihan) {
            case 1:
                System.out.print("Masukkan harga: ");
                double harga1 = input.nextDouble();

                k = new Kasir(harga1);
                break;

            case 2:
                System.out.print("Masukkan harga: ");
                double harga2 = input.nextDouble();

                System.out.print("Masukkan jumlah: ");
                int jumlah2 = input.nextInt();

                k = new Kasir(harga2, jumlah2);
                break;

            case 3:
                System.out.print("Masukkan harga: ");
                double harga3 = input.nextDouble();

                System.out.print("Masukkan jumlah: ");
                int jumlah3 = input.nextInt();

                System.out.print("Masukkan diskon (%): ");
                double diskon3 = input.nextDouble();

                k = new Kasir(harga3, jumlah3, diskon3);
                break;

            default:
                System.out.println("Pilihan tidak tersedia!");
                return;
        }

        System.out.println("\n=== HASIL TRANSAKSI ===");
        k.tampilkan();
    }
}
