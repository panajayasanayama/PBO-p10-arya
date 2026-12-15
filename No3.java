
package last;


class No3produk {
    String judul;
    String penulis;

    public No3produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class No3Komik extends No3produk {
    int jumlahHalaman;

    public No3Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis); 
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class No3Games extends No3produk {
    String waktuMain;

    public No3Games(String waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain);
    }
}
public class No3{
    
}
