//@alexander
//Determinan.java
import java.util.Scanner;

public class Determinan{
    float a, b, c;
    double D, x1, x2;
    Scanner input = new Scanner(System.in); 

    public Determinan(float a, float b, float c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    
    public Determinan(){}

    void inputABC(){
        System.out.print("a : ");
        a = input.nextFloat();

        System.out.print("b : ");
        b = input.nextFloat();

        System.out.print("c : ");
        c = input.nextFloat();
    }

    void HitungDeterminan(){
        D = b * b - (4 * a * c);
    }

    void Hitungx1x2(){
        if (D > 0){
            x1 = (-b + Math.sqrt(D)) / (2 * a);
            x2 = (-b - Math.sqrt(D)) / (2 * a);
            System.out.println("Akar-akar real dan berbeda");
            System.out.println("x1 : " + x1);
            System.out.println("x2 : " + x2);
        } else if (D == 0){
            x1 = -b / (2 * a);
            System.out.println("Akar-akar real dan kembar");
            System.out.println("x1 = x2 : " + x1);
        } else {
            double real = -b/(2*a);
            double imag = Math.sqrt(-D)/(2*a);
            System.out.println("x1 : " + real + " + " + imag + "i");
            System.out.println("x2 : " + real + " - " + imag + "i");
        }
    }

    void cetakDeterminan(){
        HitungDeterminan();
        System.out.println("=== Hasil Determinan ===");
        System.out.println("A : " + a);
        System.out.println("B : " + b);
        System.out.println("C : " + c);
        System.out.println("D : " + D);

        Hitungx1x2();
        System.out.println("========================");
    }
}

class DeterminanDemo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Determinan d = new Determinan();
        String jawab;

        System.out.print("\n === Contoh 1: Konstruktor Berparameter ===\n");
        Determinan abc = new Determinan(1f, 2f, 3f);
        abc.cetakDeterminan();

        do{
            System.out.print("\n === Contoh 2: Input Dari User ===\n");
            Determinan D = new Determinan();
            d.inputABC();
            d.cetakDeterminan();

            System.out.print("Input Data Lagi? (Y/N) : ");
            jawab = input.next();
        } while (jawab.equalsIgnoreCase("Y"));

        input.close();
    }
}