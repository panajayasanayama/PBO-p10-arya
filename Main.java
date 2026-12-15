
package last;


public class Main {
    public static void main(String[] args) {
        PersegiPanjang pp=new PersegiPanjang(5, 3);
        BujurSangkar bs=new BujurSangkar(4);
        segitiga s=new segitiga(3, 4);
        lingkaran l=new lingkaran(4);
        System.out.println("No1");
        pp.luas();
        bs.luas();
        s.luas();
        l.luas();
        
        
        
        
        System.out.println("\n\nno2");
        Dataclass d =new Dataclass();
        d.info();
        
        
        
        System.out.println("\n\nno3");
        No3Komik komik = new No3Komik(100, "One Piece", "Eiichiro Oda");
        komik.getInfoProduk();        
        No3Games games = new No3Games("100 Jam", "Minecraft", "Mojang");
        games.getInfoProduk();
        
        System.out.println("\n\nNo4");
        No4Komik ko = new No4Komik(100, "Naruto", "Masashi khisimoto");
        ko.getInfoProduk();        
        No4Games gam = new No4Games("100 Jam", "Valorant", "Riot");
        gam.getInfoProduk(); 
        
        
        System.out.println("\n\nNo5");
        No5Komik kom = new No5Komik(100, "Naruto", "Masashi khisimoto");
        kom.setJudul("naruto");
        kom.getJudul();
        kom.getInfoProduk();        
        No5Games game = new No5Games("100 Jam", "Valorant", "Riot");
        game.setJudul("Valorant");
        game.getJudul();
        game.getInfoProduk();         
        
        System.out.println("\n\nNo6");        
        No6Komik komi = new No6Komik(100, "Naruto", "Masashi khisimoto");
        komi.getInfoProduk();        
        No6Games gamee = new No6Games("100 Jam", "Valorant", "Riot");
        gamee.getInfoProduk();
        
        System.out.println("\n\nNo6");   
        mobil m=new mobil("BMW", "sedan", "Seri 2–7");
        m.informasi();
        Pesawat p=new Pesawat("jet", "jett", "seri xxx");
        p.informasi();
        KapalLaut kl=new KapalLaut("rentenn", "hawww", "reis ccc");
        kl.informasi();
        
    }
}
