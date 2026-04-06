import java.util.Scanner;

public class InsertionSort {
    public static void insertionSort(int[] list) {
        int pos, insertValue;
        for (int i = 1; i < list.length; i++) {
            insertValue = list[i];
            pos = i;
            while (pos > 0 && insertValue < list[pos - 1]) {
                System.out.println("Dịch chuyển " + list[pos - 1] + " sang phải");
                list[pos] = list[pos - 1];
                pos--;
                System.out.println("Hiện tại pos là :" + pos);

            }
            list[pos] = insertValue;
            System.out.println("Khi này vị trí thứ " + insertValue + " sẽ lấy giá trị " + pos
                    );
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Nhập vào độ dài của mảng : ");
        int size = input.nextInt();
        int[] array = new int[size];
        for (int i = 0; i < array.length; i++) {
            System.out.println(" Nhập vào phần tử thứ " + i + " của mảng :");
            array[i] = input.nextInt();
        }
        System.out.println("Mảng hiện tại là : ");
        for (int i = 0; i < array.length; i++) {
            System.out.print( array[i] + " ");
        }
        insertionSort(array);

    }
}
