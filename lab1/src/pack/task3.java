package pack;

public class task3 {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("error");
        } else {
            System.out.println("args: ");
            for (int i = 0; i < args.length; i++) {
                System.out.println("arg " + i + ": " + args[i]);
            }
        }
    }
}