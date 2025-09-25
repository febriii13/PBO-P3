class Kucing extends Hewan {
    String warna;

    @Override
    public void suara() {
        System.out.println("Kucing mengeonggg...");
    }

    public static void main(String[] args) {
        Kucing pussi = new Kucing();
        pussi.nama = "Ciko";
        pussi.warna = "Abu-abu";

        System.out.println("Nama Kucing : " + pussi.nama);
        System.out.println("Warnanya : " + pussi.warna);
        pussi.suara();
    }
}
