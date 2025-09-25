// MainPolymorphism.java
// Contoh Polymorphism

// 1. Hewan -> Burung & Ikan
class Hewan {
    public void suara() {
        System.out.println("Hewan mengeluarkan suara.");
    }
}

class Burung extends Hewan {
    @Override
    public void suara() {
        System.out.println("Burung berkicau: Cuit... Cuit...");
    }
}

class Ikan extends Hewan {
    @Override
    public void suara() {
        System.out.println("Ikan tidak bersuara, hanya mengeluarkan gelembung...");
    }
}

// =====================================
// 2. Kendaraan -> Sepeda & Motor
class Kendaraan {
    public void bergerak() {
        System.out.println("Kendaraan sedang bergerak.");
    }
}

class Sepeda extends Kendaraan {
    @Override
    public void bergerak() {
        System.out.println("Sepeda bergerak dengan dikayuh.");
    }
}

class Motor extends Kendaraan {
    @Override
    public void bergerak() {
        System.out.println("Motor bergerak dengan mesin.");
    }
}

// =====================================
// 3. Pegawai -> Manager & Staff
class Pegawai {
    public void kerja() {
        System.out.println("Pegawai bekerja.");
    }
}

class Manager extends Pegawai {
    @Override
    public void kerja() {
        System.out.println("Manager mengatur strategi dan memimpin tim.");
    }
}

class Staff extends Pegawai {
    @Override
    public void kerja() {
        System.out.println("Staff melaksanakan tugas harian.");
    }
}

// =====================================
// 4. Produk -> Pakaian & Elektronik
class Produk {
    public void infoHarga() {
        System.out.println("Harga produk belum ditentukan.");
    }
}

class Pakaian extends Produk {
    @Override
    public void infoHarga() {
        System.out.println("Harga pakaian: Rp150.000");
    }
}

class Elektronik extends Produk {
    @Override
    public void infoHarga() {
        System.out.println("Harga elektronik: Rp2.500.000");
    }
}

// =====================================
// 5. AlatMusik -> Gitar & Drum (Dynamic Method Dispatch)
class AlatMusik {
    public void bunyi() {
        System.out.println("Alat musik menghasilkan bunyi.");
    }
}

class Gitar extends AlatMusik {
    @Override
    public void bunyi() {
        System.out.println("Gitar berbunyi: Jreng... Jreng...");
    }
}

class Drum extends AlatMusik {
    @Override
    public void bunyi() {
        System.out.println("Drum berbunyi: Dug... Dug...");
    }
}


public class MainPolymorphism {
    public static void main(String[] args) {
        
        Hewan h1 = new Burung();
        Hewan h2 = new Ikan();
        h1.suara();
        h2.suara();

        System.out.println();

        
        Kendaraan k1 = new Sepeda();
        Kendaraan k2 = new Motor();
        k1.bergerak();
        k2.bergerak();

        System.out.println();

  
        Pegawai p1 = new Manager();
        Pegawai p2 = new Staff();
        p1.kerja();
        p2.kerja();

        System.out.println();

     
        Produk pr1 = new Pakaian();
        Produk pr2 = new Elektronik();
        pr1.infoHarga();
        pr2.infoHarga();

        System.out.println();

    
        AlatMusik musik;
        musik = new Gitar();
        musik.bunyi();

        musik = new Drum();
        musik.bunyi();
    }
}
