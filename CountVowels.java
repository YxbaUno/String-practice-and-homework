import java.util.Scanner;
public class CountVowels {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your word: ");
        String word = sc.next();
        int vowels = 0;
        for (int i = 0; i < word.length(); i++) {
            if (Character.toLowerCase(word.charAt(i)) == 'a') {
                vowels++;
            } else if (Character.toLowerCase(word.charAt(i)) == 'e') {
                vowels++;
            } else if (Character.toLowerCase(word.charAt(i)) == 'u') {
                vowels++;
            } else if (Character.toLowerCase(word.charAt(i)) == 'i') {
                vowels++;
            } else if (Character.toLowerCase(word.charAt(i)) == 'o') {
                vowels++;
            }
        }
        System.out.print("Vowels: " + vowels);
    }
}
