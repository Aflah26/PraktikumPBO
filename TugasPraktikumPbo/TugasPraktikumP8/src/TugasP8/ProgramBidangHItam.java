package TugasP8;


class PersegiPanjang {
    double panjang;
    double lebar;

    PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    double hitungLuas() {
        return panjang * lebar;
    }
}

class BidangHitam {

    double hitungLuas(PersegiPanjang luar,
                      PersegiPanjang dalam) {

        return luar.hitungLuas() - dalam.hitungLuas();
    }
}

public class ProgramBidangHItam {
    public static void main(String[] args) {

        PersegiPanjang luar =
            new PersegiPanjang(10, 5);

        PersegiPanjang dalam =
            new PersegiPanjang(8, 4);

        BidangHitam hitam = new BidangHitam();

        System.out.println("Luas persegi panjang luar: "
            + luar.hitungLuas());

        System.out.println("Luas persegi panjang dalam: "
            + dalam.hitungLuas());

        System.out.println("Luas bidang hitam: "
            + hitam.hitungLuas(luar, dalam));
    }
}
