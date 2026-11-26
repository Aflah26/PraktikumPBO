package TugasP7;

public class SumpahPemuda {

    SumpahPemuda() {
        System.out.println("Kami putra dan putri Indonesia");
    }

    void tampilkanSumpah() {

        System.out.println(
            "1. Kami putra dan putri Indonesia, "
            + "mengaku bertumpah darah yang satu, "
            + "tanah air Indonesia."
        );

        System.out.println(
            "2. Kami putra dan putri Indonesia, "
            + "mengaku berbangsa yang satu, "
            + "bangsa Indonesia."
        );

        System.out.println(
            "3. Kami putra dan putri Indonesia, "
            + "menjunjung bahasa persatuan, "
            + "bahasa Indonesia."
        );
    }

    public static void main(String[] args) {

        SumpahPemuda sp = new SumpahPemuda();

        sp.tampilkanSumpah();
    }
}