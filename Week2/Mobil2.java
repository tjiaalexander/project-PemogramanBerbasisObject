public class Mobil2{
    String namaMobil;
    int roda = 4;
    int body = 1;
    static int mesin = 1;
    static void maju(){
        System.out.println("Maju...");
    }
    void mundur(){
        System.out.println("Mundur...");
    }
    void belok(){
        System.out.println("Belok...");
    }
    void hidupkanMobil(String nama){
        System.out.println("Hidupkan Mobil " + nama);
    }
    void ubahGigiMobil(String nama){
        System.out.println("Ubah Gigi Mobil " + nama);
    }
    void matikanMobil(String nama){
        System.out.println("Matikan Mobil " + nama);
    }
    void belok(String nama){
        System.out.println("Ubah Gigi Mobil " + nama);
    }
}

class tesMobil2{
    public static void main(String[] args){
        Mobil2 avanza = new Mobil2();
        Mobil2 xenia = new Mobil2();
        avanza.hidupkanMobil("Silver Metalic");
        avanza.matikanMobil("Silver Metalic");
        avanza.maju();
        avanza.mundur();
        avanza.belok();
        
        xenia.namaMobil = "Xenia";
        avanza.namaMobil = "Avanza";

        System.out.println("Roda Avanza : " + avanza.roda);
        System.out.println("Mesin Avanza : " + avanza.mesin);
        System.out.println("Roda Xenia : " + xenia.roda);
        System.out.println("Mesin Xenia : " + xenia.mesin);
    }
}