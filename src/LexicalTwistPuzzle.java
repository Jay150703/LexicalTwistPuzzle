import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class LexicalTwistPuzzle {

    public static void main(String[] args) {

        System.out.println("Lexical Twist Puzzle");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first word: ");
        String firstWord = scanner.nextLine();

        System.out.print("Enter second word: ");
        String secondWord = scanner.nextLine();

        if (firstWord.contains(" ") || secondWord.contains(" ")) {
            System.out.println("Invalid word detected.");
            return;
        }

        String reversed = new StringBuilder(firstWord)
                .reverse()
                .toString();

        if (reversed.equalsIgnoreCase(secondWord)) {

            String transformed = reversed
                    .toLowerCase()
                    .replaceAll("[aeiou]", "@");

            System.out.println(transformed);

        } else {

            String combined = (firstWord + secondWord)
                    .toUpperCase();

            int vowels = 0;
            int consonants = 0;

            for (char c : combined.toCharArray()) {
                if ("AEIOU".indexOf(c) != -1) vowels++;
                else if (Character.isLetter(c)) consonants++;
            }

            Set<Character> unique = new LinkedHashSet<>();

            for (char c : combined.toCharArray()) {
                unique.add(c);
            }

            int printed = 0;

            if (vowels > consonants) {

                for (char c : unique) {
                    if ("AEIOU".indexOf(c) != -1) {
                        System.out.print(c + " ");
                        if (++printed == 2) break;
                    }
                }

            } else if (consonants > vowels) {

                for (char c : unique) {
                    if (Character.isLetter(c)
                            && "AEIOU".indexOf(c) == -1) {
                        System.out.print(c + " ");
                        if (++printed == 2) break;
                    }
                }

            } else {
                System.out.println("Vowels and consonants are equal");
            }
        }

        scanner.close();
    }
}
