package last;


class No4produk {
    String judul;
    String penulis;

    public No4produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class No4Komik extends No5produk {
    int jumlahHalaman;

    public No4Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis); 
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class No4Games extends No5produk {
    String waktuMain;

    public No4Games(String waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain);
    }
}
public class No4 {
    
}
