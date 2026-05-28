//@alexander - a112416046

import java.util.Scanner; //library untuk input data
public class Nilai{
    String nim, nama;
    float nilaiUTS, nilaiTGS, nilaiUAS, pNilaiUTS, pNilaiTGS, pNilaiUAS, nilaiAkhir;
    Scanner in = new Scanner(System.in);

    public Nilai(){}

    public Nilai(String nim, String nama, float nilaiUTS, float nilaiTGS, 
        float nilaiUAS){
            this.nim = nim;
            this.nama = nama;
            this.nilaiTGS = nilaiTGS;
            this.nilaiUTS = nilaiUTS;
            this.nilaiUAS = nilaiUAS;
        }
        void setNim(String nim){ //fungsi Setter
            this.nim = nim;
        } 
        String getNim(){ //fungsi Getter
            return nim;
        }
        void setNama(String nama){
            this.nama = nama;
        }
        String getNama(){
            return nama;
        }
        void setTGS(float nilaiTGS){ //fungsi Setter
            this.nilaiTGS = nilaiTGS;
        } 
        float getTGS(){ //fungsi Getter
            return nilaiTGS;
        }
        void setUTS(float nilaiUTS){ //fungsi Setter
            this.nilaiUTS = nilaiUTS;
        } 
        float getUTS(){ //fungsi Getter
            return nilaiUTS;
        }
        void setUAS(float nilaiUAS){ //fungsi Setter
            this.nilaiUAS = nilaiUAS;
        } 
        float getUAS(){ //fungsi Getter
            return nilaiUAS;
        }

    public void isiData(){
        System.out.println("NIM : "); nim = in.nextLine();
        System.out.println("Nama : "); nama = in.nextLine();
        System.out.println("Nilai TGS : "); nilaiTGS = in.nextFloat();
        System.out.println("Nilai UTS : "); nilaiUTS = in.nextFloat();
        System.out.println("Nilai UAS : "); nilaiUAS = in.nextFloat();
    }
        void hitungNilai(){
            pNilaiTGS = 0.3f*nilaiTGS;
            pNilaiUTS = 0.35f*nilaiUTS;
            pNilaiUAS = 0.35f*nilaiTGS;
            nilaiAkhir = pNilaiTGS + pNilaiUTS + pNilaiUAS;
        }
        void cetakNilai(){
            System.out.println("NIM : " + nim);
            System.out.println("Nama : " + nama);
            System.out.println("Nilai Tugas : " + nilaiTGS);
            System.out.println("Nilai UTS : " + nilaiUTS);
            System.out.println("nilai UAS : " + nilaiUAS);
        }
}

class nilaiDemo{
    public static void main(String[] args){
        Nilai nilaiKu = new Nilai();
        Nilai nilaiMu = new Nilai("A11.2024.11111", "GIO", 90, 100, 89);
        nilaiKu.nim = "A11.2024.16046";
        nilaiKu.nama = "Alexander Bangkit Sugiharto Pranoto";
        nilaiKu.nilaiTGS = 100;
        nilaiKu.nilaiTGS = 100;
        nilaiKu.nilaiTGS = 100;
        nilaiKu.hitungNilai();
        nilaiKu.cetakNilai();
        nilaiMu.hitungNilai();
        nilaiMu.cetakNilai();

        Nilai nilaiNya = new Nilai();
        nilaiNya.setNim("A11.2026.01010");
        nilaiNya.setNama("Ardi");
        nilaiNya.setUTS(87);
        nilaiNya.hitungNilai();
        nilaiNya.cetakNilai();

        Nilai nilaiAlex = new Nilai();
        nilaiAlex.isiData();
        nilaiAlex.hitungNilai();
        nilaiAlex.cetakNilai();
    }
}