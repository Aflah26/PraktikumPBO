package TugasP8;


import java.util.Scanner;

class KonversiBiner {
    String ubah(int angka) {
        if (angka == 0) {
            return "0";
        }

        String hasil = "";

        while (angka > 0) {
            hasil = (angka % 2) + hasil;
            angka = angka / 2;
        }

        return hasil;
    }
}

public class ProgramBiner {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        KonversiBiner b = new KonversiBiner();

        System.out.print("Masukkan bilangan desimal: ");
        int angka = input.nextInt();

        if (angka < 0) {
            System.out.println("Masukkan bilangan positif.");
        } else {
            System.out.println("Bilangan biner = " + b.ubah(angka));
        }
    }
}
