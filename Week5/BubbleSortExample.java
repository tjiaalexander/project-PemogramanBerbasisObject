//@alexander - a112416046
//BubbleSortExample.java
public class BubbleSortExample {

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        int it = 1;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }

            // cetak setiap iterasi
            for (int value = 0; value < n; value++) {
                System.out.print(arr[value] + " ");
            }
            System.out.println(" ---> iterasi ke-" + it);
            it++;
        }
    }

    public static void main(String[] args) {
        int[] data = {5, 3, 8, 4, 2};

        bubbleSort(data);
    }
}