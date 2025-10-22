package pack;

public class task5 {
    public static long factorial(int n) {
        long result = 1;
        for (int i = 2; i <= n; i++) {
            result = result * i;
        }
        return result;
    }

    public static void main(String[] args) {
        int number = 5;

        long fact = factorial(number);

        System.out.println("Факториал числа " + number + " равен: " + fact);

        System.out.println("\nПроверка метода для чисел 0 до 5:");
        for (int i = 0; i <= 5; i++) {
            System.out.println(i + "! = " + factorial(i));
        }
    }
}