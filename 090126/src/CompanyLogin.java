import java.util.Scanner;

class CompanyLogin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int correctPassword = 1234;
        boolean success = false;

        for (int i = 1; i <= 3; i++) {
            int enteredPassword = sc.nextInt();

            if (enteredPassword == correctPassword) {
                success = true;
                break;
            }
        }

        if (success) {
            System.out.println("LOGIN SUCCESSFUL");
        } else {
            System.out.println("ACCOUNT LOCKED");
        }
        sc.close();
    }
}
