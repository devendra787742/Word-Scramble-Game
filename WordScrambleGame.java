import java.util.*;

public class WordScrambleGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        String[] words = {"java", "computer", "game", "programming", "keyboard"};

        String word = words[rand.nextInt(words.length)];
        char[] letters = word.toCharArray();

        // Shuffle letters
        for (int i = 0; i < letters.length; i++) {
            int j = rand.nextInt(letters.length);
            char temp = letters[i];
            letters[i] = letters[j];
            letters[j] = temp;
        }

        String scrambled = new String(letters);

        System.out.println("🎮 Word Scramble Game");
        System.out.println("Guess the word: " + scrambled);

        System.out.print("Your answer: ");
        String guess = sc.nextLine();

        if (guess.equalsIgnoreCase(word)) {
            System.out.println("🎉 Correct!");
        } else {
            System.out.println("❌ Wrong! The correct word was: " + word);
        }
    }
}