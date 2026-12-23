import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter size of array: ");
        int size = scanner.nextInt();
        int[] array = new int[size];
        System.out.println("Enter elements of array: ");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }
        System.out.println("Before sorting, array elements are: ");
        System.out.println("Elements of array are: ");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        int i=0;
        int j=size-1;
        while (i < j) {
            int temp = array[i];
            array[i] = array[j];
            array[j] = temp;
            i++;
            j--;
        }
        System.out.println("After ");
        for (int k = 0; k < size; k++) {
            System.out.print(array[k] + " ");
        }
    }
}