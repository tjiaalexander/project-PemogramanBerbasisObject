import java.io.*;

public class Pecah {
    int bil, p;
    BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

    public Pecah(){}

    void inputBil() throws IOException {
        System.out.print("Bil : ");
        bil = Integer.parseInt(input.readLine());
    }

    void cetakBil() throws IOException {
        // Cetak kelipatan 5
        for (int i = 1; i <= bil; i++) {
            System.out.print(i + " ");
            if (i % 5 == 0)
                System.out.println();
        }

        System.out.print("\nPecah : ");
        p = Integer.parseInt(input.readLine());

        // Cetak sesuai input p
        for (int i = 1; i <= bil; i++) {
            System.out.print(i + " ");
            if (i % p == 0)
                System.out.println();
        }
    }
}

class pecahDemo {
    public static void main(String[] args) throws IOException {
        Pecah p = new Pecah();
        p.inputBil();
        p.cetakBil();
    }
}