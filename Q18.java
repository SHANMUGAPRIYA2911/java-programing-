import java.util.Scanner;
public class Q18 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your date of birth (day month year): ");
        int day = scanner.nextInt();
        int month = scanner.nextInt();
        int year = scanner.nextInt();
        System.out.printf("%02d/%02d/%04d%n", day, month, year);
        scanner.close();
    }
}