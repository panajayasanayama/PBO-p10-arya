
package last;

abstract class No6produk {
    protected String judul;
    protected String penulis;

    abstract void getInfoProduk();
}

class No6Komik extends No6produk {
    int jumlahHalaman;

    public No6Komik(int jumlahHalaman, String judul, String penulis) {
        this.judul=judul;
        this.penulis=penulis;
        this.jumlahHalaman = jumlahHalaman;
    }



    @Override
    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class No6Games extends No6produk {
    String waktuMain;

    public No6Games(String waktuMain, String judul, String penulis) {
        this.judul=judul;
        this.penulis=penulis;
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
        System.out.println("Waktu Main: " + waktuMain);
    }
}

public class No6 {
    
}
