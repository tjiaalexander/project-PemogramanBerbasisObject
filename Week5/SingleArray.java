import java.util.Scanner;

public class SingleArray {
    int j;
    int[] nilai;

    Scanner input = new Scanner(System.in);

    public SingleArray(){}

    public SingleArray(int j){
        this.j = j;
    }

    void inputData(){
        System.out.print("Jumlah Data : ");
        j = input.nextInt();

        nilai = new int[j];

        for (int i = 0; i < j; i++){
            System.out.print("Data ke - " + (i+1) + " = ");
            nilai[i] = input.nextInt();
        }
    }

    void cetakData(){
        for(int i = 0; i < j; i++){
            System.out.println("Hasil Nilai ["+i+"] = " + nilai[i]);
        }
    }
}

class SingleArrayDemo{
    public static void main(String[] args){
        SingleArray sa = new SingleArray();
        sa.inputData();
        sa.cetakData();
    }
}