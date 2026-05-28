public class Mobil1{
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
}

class tesMobil1{
    public static void main(String[] args){
        Mobil1 avanza = new Mobil1();
        Mobil1 pajero = new Mobil1();
        avanza.maju();
        avanza.belok();
        
        System.out.println("Roda : " + avanza.roda);
        System.out.println("Mesin : " + avanza.mesin);

        pajero.belok();
        pajero.roda=6;
        System.out.println("Roda : " + pajero.roda);
    }
}