import java.util.Scanner;

class ATMWithdrawal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int balance = sc.nextInt();
        int withdraw = sc.nextInt();

        if (withdraw % 100 != 0) {
            System.out.println("INVALID AMOUNT");
        } else if (balance < withdraw) {
            System.out.println("INSUFFICIENT BALANCE");
        } else {
            System.out.println("WITHDRAWAL SUCCESSFUL");
        }
        sc.close();
    }
}
