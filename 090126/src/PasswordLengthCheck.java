import java.util.Scanner;

public class PasswordLengthCheck {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int length = sc.nextInt();
		
		if(length >= 8) {
			System.out.println("STRONG PASSWORD");
		}
		else {
			System.out.println("WEAK PASSWORD");
		}
		sc.close();
	}

}
