public class Matematika{
    int hasil;
    float hasil1;

    void pertambahan(int a, int b){
        hasil = a + b;
        System.out.println("Pertambahan : "+a+" + "+b+" = "+hasil);
    }
    void pengurangan(int a, int b){
        hasil = a - b;
        System.out.println("Pengurangan : "+a+" - "+b+" = "+hasil);
    }
    void perkalian(int a, int b){
        hasil = a * b;
        System.out.println("Perkalian : "+a+" * "+b+" = "+hasil);
    }
    void pembagian(int a, int b){
        hasil = a / b;
        System.out.println("Pembagian : "+a+" / "+b+" = "+hasil);
    }
    
    void pertambahan(float a, float b){
        hasil1 = a + b;
        System.out.println("Pertambahan : "+a+" + "+b+" = "+hasil1);
    }
    void pengurangan(float a, float b){
        hasil1 = a - b;
        System.out.println("Pengurangan : "+a+" - "+b+" = "+hasil1);
    }
    void perkalian(float a, float b){
        hasil1 = a * b;
        System.out.println("Perkalian : "+a+" * "+b+" = "+hasil1);
    }
    void pembagian(float a, float b){
        hasil1 = a / b;
        System.out.println("Pembagian : "+a+" / "+b+" = "+hasil1);
    }
}

class matematikaDemo{
    public static void main(String[] args){
        Matematika mtk = new Matematika();
        mtk.pertambahan(20, 20);
        mtk.pengurangan(20, 20);
        mtk.perkalian(20, 20);
        mtk.pembagian(20, 20);

        Matematika mtkKu = new Matematika();
        mtkKu.pertambahan(20.5f, 20.5f);
        mtkKu.pengurangan(20.5f, 20.5f);
        mtkKu.perkalian(20.5f, 20.5f);
        mtkKu.pembagian(20.5f, 20.5f);
    }
}