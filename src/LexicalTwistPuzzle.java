import java.util.Scanner;

public class LexicalTwistPuzzle {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Lexical Twist Puzzle");

        System.out.print("Enter first word: ");
        String firstWord = scanner.nextLine();

        System.out.print("Enter second word: ");
        String secondWord = scanner.nextLine();

        if (!WordValidator.isValid(firstWord)
                || !WordValidator.isValid(secondWord)) {

            System.out.println("Invalid word detected.");
            return;
        }

        LexicalAnalyzer analyzer =
                new LexicalAnalyzer(firstWord, secondWord);

        analyzer.process();

        scanner.close();
    }
}
