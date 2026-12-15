
package last;


class No5produk {
    protected String judul;
    protected String penulis;

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public No5produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoProduk() {
        System.out.println("Judul: " + judul);
        System.out.println("Penulis: " + penulis);
    }
}

class No5Komik extends No5produk {
    int jumlahHalaman;

    public No5Komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis); 
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Jumlah Halaman: " + jumlahHalaman);
    }
}

class No5Games extends No5produk {
    String waktuMain;

    public No5Games(String waktuMain, String judul, String penulis) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public void getInfoProduk() {
        super.getInfoProduk();
        System.out.println("Waktu Main: " + waktuMain);
    }
}
public class No5 {
    
}
