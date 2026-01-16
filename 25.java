import java.util.Scanner;

public class PasswordCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String password = "1234";

        System.out.print("Parolni kiriting: ");
        String input = sc.nextLine();

        if (input.equals(password)) {
            System.out.println("Kirish muvaffaqiyatli!");
        } else {
            System.out.println("Noto'g'ri parol!");
        }
    }
}
