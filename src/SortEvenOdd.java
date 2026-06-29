import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class SortEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập kích thước mảng: ");
        int n = Integer.parseInt(sc.nextLine());
        int[] a = new int[n];

        if (n == 0){
            System.err.println("Mảng không có phần tử!");
            return;
        }else {
            for (int i = 0; i < n; i++) {
                System.out.print("Nhập phần tử: ");
                a[i] = Integer.parseInt(sc.nextLine());
            }
        }
        System.out.print("Hiển thị mảng: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println("\n---- Mảng đã sắp xếp chẵn đứng trước, lẻ đứng sau, giữ nguyên thứ tự -----");
        System.out.print("Mảng sau khi sắp xếp: ");
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0){
                System.out.print(a[i] + " ");
            }
        }
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 !=0){
                System.out.print(a[i] + " ");
            }
        }
    }
}