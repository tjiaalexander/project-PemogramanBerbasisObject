//@alexander - a112416046
//KonversiDetik.java

import java.util.Scanner;
public class KonversiDetik {
    int totalDetik, detikAsli, hari, jam, menit, detik;

    public KonversiDetik() {}

    public KonversiDetik(int detikInput) {
        this.totalDetik = detikInput;
        this.detikAsli = detikInput;
    }

    void hitungKonversi() {
        hari = totalDetik / 86400;
        totalDetik = totalDetik % 86400;

        jam = totalDetik / 3600;
        totalDetik = totalDetik % 3600;

        menit = totalDetik / 60;
        detik = totalDetik % 60;
    }

    void cetak() {
        System.out.println("=== Hasil Konversi Detik ===");
        System.out.println("Detik Awal : " + detikAsli + " detik");
        System.out.println("Hari : " + hari);
        System.out.println("Jam : " + jam);
        System.out.println("Menit : " + menit);
        System.out.println("Detik : " + detik);
        System.out.println("============================");
    }
}

class KonversiDetikDemo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String jawab;

        do {
            System.out.print("Masukkan Jumlah Detik : ");
            int totalDetik = input.nextInt();

            KonversiDetik kd = new KonversiDetik(totalDetik);
            kd.hitungKonversi();
            kd.cetak();

            System.out.print("Ulangi lagi? (y/n) : ");
            jawab = input.next(); // lebih aman daripada nextLine()
        } while (jawab.equalsIgnoreCase("y"));

        System.out.println("Terima kasih telah menggunakan program!");
        input.close();

        
    }
}