package pack;
import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = sc.nextInt();
        int[] array = new int[count];
        int sum = 0;
        int max = 0;
        int min = 100000000;
        int i = 0;

        do {
            array[i] = sc.nextInt();
            if (max < array[i]) { max = array[i]; }
            else if (min > array[i]) { min = array[i]; }
            sum += array[i];
            i++;
        } while (i < count);

        System.out.println("Max: " + max + '\n'
                + "Min: " + min + '\n' + "Sum: " + sum);
    }
}