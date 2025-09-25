class Hewan {
    String Nama;

    public void suara() {
        System.out.println("Suara Hewan");
    }
}

class Anjing extends Hewan {
    String Warna;

    @Override
    public void suara() {
        System.out.println("Anjing Menggonggong.....");
    }
}

public class AnjingMain {
    public static void main(String[] args) {
        Anjing anjingku = new Anjing();
        anjingku.Nama = "niko";
        anjingku.Warna = "hitam";

        System.out.println("Nama Anjing : " + anjingku.Nama);
        System.out.println("Warnanya : " + anjingku.Warna);
        anjingku.suara();
    }
}
