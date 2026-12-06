import java.util.Scanner;
public class FrequentChar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your text: ");
        String word = sc.nextLine().toLowerCase();
        char most = ' ';
        int max = 0;
        for (int i = 0; i < word.length(); i++) {
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(i) == word.charAt(j)) {
                    count++;
                }
            }
            if (count > max && word.charAt(i) != ' ') {
                max = count;
                most = word.charAt(i);
            }
        }
        System.out.println("Most frequent character: " + most);
        System.out.println("Frequency: " + max);
    }
}
