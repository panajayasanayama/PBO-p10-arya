
package last;

class Kendaraan{
    String model;

    public Kendaraan(String model) {
        this.model = model;
    }
    
    void informasi(){
        System.out.println("ini mah class nya");
    }
}
class mobil extends Kendaraan{
    String nama,jenis;

    public mobil(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    
    @Override
    void informasi(){
        System.out.println("model:"+model);
        System.out.println("nama:"+nama);
        System.out.println("jenis:"+jenis);
    }
}
class Pesawat extends Kendaraan{
    String nama,jenis;

    public Pesawat(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    
    @Override
    void informasi(){
        System.out.println("model:"+model);
        System.out.println("nama:"+nama);
        System.out.println("jenis:"+jenis);
    }
}
class KapalLaut extends Kendaraan{
    String nama,jenis;

    public KapalLaut(String nama, String jenis, String model) {
        super(model);
        this.nama = nama;
        this.jenis = jenis;
    }
    
    @Override
    void informasi(){
        System.out.println("model:"+model);
        System.out.println("nama:"+nama);
        System.out.println("jenis:"+jenis);
    }
}

public class No7 {
    
}
