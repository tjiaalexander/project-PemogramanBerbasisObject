import java.util.Scanner;

public class Suhu {
    int celcius;
    float hasil;
    Scanner in = new Scanner(System.in);

    // Constructor
    public Suhu() {}

    public Suhu(int celcius) {
        this.celcius = celcius;
    }

    // Input suhu
    void inputCelcius() {
        System.out.print("Masukkan suhu dalam Celcius: ");
        celcius = in.nextInt();
    }

    // Celcius ke Kelvin
    void celciusToKelvin() {
        hasil = celcius + 273.15f;
        System.out.println(celcius + " C = " + hasil + " K");
    }

    float CTK() {
        return celcius + 273.15f;
    }

    // Celcius ke Fahrenheit
    void celciusToFarenheit() {
        hasil = celcius * 1.8f + 32;
        System.out.println(celcius + " C = " + hasil + " F");
    }

    float CTF() {
        return celcius * 1.8f + 32;
    }

    // Celcius ke Reamur
    void celciusToReamur() {
        hasil = celcius * 0.8f;
        System.out.println(celcius + " C = " + hasil + " Re");
    }

    float CTR() {
        return celcius * 0.8f;
    }

    // Cetak semua
    void cetakSuhu() {
        System.out.println("Suhu dalam Celcius   : " + celcius);
        System.out.println("Suhu dalam Fahrenheit: " + CTF());
        System.out.println("Suhu dalam Reamur    : " + CTR());
        System.out.println("Suhu dalam Kelvin    : " + CTK());
    }
}

class SuhuDemo {
    public static void main(String[] args) {
        Suhu suhu = new Suhu();
        suhu.inputCelcius();
        suhu.cetakSuhu();
    }
}
