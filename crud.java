import java.util.ArrayList;
import java.util.Scanner;

public class SimpleLogin {
    static class User {
        String username;
        String password;

        User(String u, String p) {
            username = u;
            password = p;
        }
    }

    static ArrayList<User> users = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void register() {
        System.out.print("Yangi username kiriting: ");
        String username = scanner.nextLine();

        for (User user : users) {
            if (user.username.equals(username)) {
                System.out.println("Bu username allaqachon mavjud!");
                return;
            }
        }

        System.out.print("Parol kiriting: ");
        String password = scanner.nextLine();

        users.add(new User(username, password));
        System.out.println("Ro'yxatdan muvaffaqiyatli o'tdingiz!");
    }

    public static void login() {
        System.out.print("Username kiriting: ");
        String username = scanner.nextLine();

        System.out.print("Parol kiriting: ");
        String password = scanner.nextLine();

        for (User user : users) {
            if (user.username.equals(username) && user.password.equals(password)) {
                System.out.println("Xush kelibsiz, " + username + "!");
                return;
            }
        }
        System.out.println("Username yoki parol noto'g'ri!");
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Register\n2. Login\n3. Chiqish");
            System.out.print("Tanlovingiz: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    System.out.println("Dasturdan chiqish.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Noto'g'ri tanlov.");
            }
        }
    }
}

