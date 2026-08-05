import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите первое слово: ");
        String s1 = scanner.nextLine().toLowerCase();
        System.out.print("Введите второе слово: ");
        String s2 = scanner.nextLine().toLowerCase();
        boolean isAnagram = true;
        char[] lettersS1 = s1.toCharArray();
        char[] lettersS2 = s2.toCharArray();

        if (!(s1.length() == s2.length())) {
            isAnagram = false;
            System.out.println("Слова " + s1 + " " + s2 + " не являются анаграммами");
        }
        if (isAnagram == true) {
                Arrays.sort(lettersS1);
                Arrays.sort(lettersS2);
            boolean isAnagram2 = Arrays.equals(lettersS1, lettersS2);
            if (isAnagram2 == true) {
                System.out.println("Слова " + s1 + " и " + s2 + " являются анаграммами!");
            } else {
                System.out.println("Слова " + s1 + " и " + s2 + " не являются анаграммами");
            }
        }
    }
}