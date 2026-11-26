package TugasP7;

import java.util.Scanner;

public class TebakTanggal {

    int hitungTanggal(int bulan, int tanggal) {
        return (bulan * 100) + tanggal;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        TebakTanggal tebak = new TebakTanggal();

        System.out.print("Masukkan bulan lahir (1-12): ");
        int bulan = input.nextInt();

        System.out.print("Masukkan tanggal lahir: ");
        int tanggal = input.nextInt();

        int hasil = tebak.hitungTanggal(bulan, tanggal);

        System.out.println("Hasil akhirnya adalah: " + hasil);
    }
}