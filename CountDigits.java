import java.util.Scanner;
public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your word: ");
        String word = sc.next();
        int digits = 0;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == '0') {
                digits++;
            } else if (word.charAt(i) == '1') {
                digits++;
            } else if (word.charAt(i) == '2') {
                digits++;
            } else if (word.charAt(i) == '3') {
                digits++;
            } else if (word.charAt(i) == '4') {
                digits++;
            } else if (word.charAt(i) == '5') {
                digits++;
            } else if (word.charAt(i) == '6') {
                digits++;
            } else if (word.charAt(i) == '7') {
                digits++;
            } else if (word.charAt(i) == '8') {
                digits++;
            } else if (word.charAt(i) == '9') {
                digits++;
            }
        }
        System.out.println("Digits: " + digits);
    }
}
