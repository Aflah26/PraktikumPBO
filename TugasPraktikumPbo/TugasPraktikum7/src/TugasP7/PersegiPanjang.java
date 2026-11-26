package TugasP7;

import java.util.Scanner;

public class PersegiPanjang {

    int panjang, lebar;

    int hitungKeliling() {
        return 2 * (panjang + lebar);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        
        PersegiPanjang pp = new PersegiPanjang();

        System.out.print("Masukkan panjang: ");
        pp.panjang = input.nextInt();

        System.out.print("Masukkan lebar: ");
        pp.lebar = input.nextInt();

        System.out.println("Keliling Persegi Panjang: "
                + pp.hitungKeliling());
    }
}