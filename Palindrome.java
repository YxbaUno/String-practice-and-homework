import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your word: ");
        String word = sc.next();
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }
        if (word.equalsIgnoreCase(reversed)) {
            System.out.println("Your word is palindrome");
        } else {
            System.out.println("Your word is not palindrome");
        }
    }
}
