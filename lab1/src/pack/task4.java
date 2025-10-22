package pack;

public class task4 {
    public static void main(String[] args) {
        System.out.println("Первые 10 чисел гармонического ряда:");

        for (int n = 1; n <= 10; n++) {
            double harmNumb = 0.0;

            for (int i = 1; i <= n; i++) {
                harmNumb += 1.0 / i;
            }

            System.out.printf("H(%d) = %-15.10f%n", n, harmNumb);
        }
    }
}