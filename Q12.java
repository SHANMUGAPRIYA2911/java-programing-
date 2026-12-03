import java.util.Scanner;

public class Q12 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int asciiValue = scanner.nextInt();

        System.out.println((char) asciiValue);

        scanner.close();
    }
}