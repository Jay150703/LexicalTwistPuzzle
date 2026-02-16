import java.util.LinkedHashSet;
import java.util.Set;

public class LexicalAnalyzer {

    private String firstWord;
    private String secondWord;

    public LexicalAnalyzer(String firstWord,
                           String secondWord) {
        this.firstWord = firstWord;
        this.secondWord = secondWord;
    }

    public void process() {

        String reversed = new StringBuilder(firstWord)
                .reverse()
                .toString();

        if (reversed.equalsIgnoreCase(secondWord)) {
            transform(reversed);
        } else {
            combineAndAnalyze();
        }
    }

    private void transform(String word) {
        String result = word
                .toLowerCase()
                .replaceAll("[aeiou]", "@");

        System.out.println(result);
    }

    private void combineAndAnalyze() {

        String combined =
                (firstWord + secondWord).toUpperCase();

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
            System.out.println(
                    "Vowels and consonants are equal");
        }
    }
}
