public class lingkaran{
    public static void main(String[] args){
        float phi, luas, kel;
        phi = 3.14f;

        int r;
        r = 7;

        luas = phi*(r*r);
        kel = 2*phi*r;

        System.out.println("Phi : " + phi);
        System.out.println("Jari - jari : " + r);
        System.out.println("Luas : " + luas);
        System.out.println("Keliling: " + kel);
    }
}