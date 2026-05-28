public class segitiga{
    public static void main(String[] args){
        int a, b, c, t;
        a = 5;
        b = 6;
        c = 7;
        t = 8;
        
        float luas, kel;
        luas = 0.5f*a*t;
        kel = a+b+c;

        System.out.println("a : " + a);
        System.out.println("b : " + b);
        System.out.println("c : " + c);
        System.out.println("t : " + t);
        System.out.println("Luas : " + luas);
        System.out.println("Keliling: " + kel);
    }
}