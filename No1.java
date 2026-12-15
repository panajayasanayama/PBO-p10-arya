
package last;

class Bentuk{
    void luas(){
        int luas=0;
    }
}

class PersegiPanjang extends Bentuk{
    double panjang,lebar;

    public PersegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }
    
     @Override
     void luas(){
        double luas=this.panjang*this.lebar;
         System.out.println("luas Persegi Panjang:"+luas);
    }   
}
class BujurSangkar extends Bentuk{
    double sisi;

    public BujurSangkar(double sisi) {
        this.sisi = sisi;
    }
    
    @Override
    void luas(){
        double luas=this.sisi*this.sisi;
         System.out.println("luas Bujur Sangkar:"+luas);
    }
}
class segitiga extends Bentuk{
    double alas,tinggi;

    public segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }
    
    @Override
    void luas(){
        double luas=0.5*this.alas*this.tinggi;
        System.out.println("luas segitiga:"+luas);
    } 
}
class lingkaran extends Bentuk{
    double jari;

    public lingkaran(double jari) {
        this.jari = jari;
    }
    
    @Override
    void luas(){
        double luas=3.14*this.jari*this.jari;
        System.out.println("luas Lingkaran:"+luas);
    }    
}
public class No1 {
    
}
