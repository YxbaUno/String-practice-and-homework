import java.util.Scanner;
public class CountWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your text: ");
        String word = sc.nextLine();
        int words = 1;
        for (int i = 0; i < word.length(); i++) {
            if (word.charAt(i) == ' ') {
                words++;
            }
        }
        System.out.println("Your text has " + words + " words");
    }
}
