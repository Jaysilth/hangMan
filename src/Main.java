import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        // JAVA HANGMAN GAME

        String filePath = "words.txt"; // File containing words
        ArrayList<String> words = new ArrayList<>(); // Store all words

        // Read words from file
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){

            String line;
            while((line = reader.readLine()) != null){
                words.add(line.trim()); // Add each word to list
            }
        }
        catch (FileNotFoundException e){
            System.out.println("could not find file");
        } catch (IOException e){
            System.out.println("something went wrong");
        } catch (IllegalArgumentException e) {
            System.out.println("should work now");
        }

        // Pick a random word
        Random random = new Random();
        String word = words.get(random.nextInt(words.size()));

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>(); // Track guessed letters
        int wrongGuess = 0; // Count wrong guesses

        // Fill wordState with underscores
        for (int i = 0; i < word.length(); i++) {
            wordState.add('_');
        }

        System.out.println("***********************");
        System.out.println("Welcome to Java Hangman");
        System.out.println("***********************");

        // Game loop
        while (wrongGuess < 6){

            // Show hangman art and current word state
            System.out.print(getHangmanArt(wrongGuess));
            System.out.print("Word: ");
            for (char c : wordState){
                System.out.print(c + " ");
            }
            System.out.println();

            // Get user guess
            System.out.print("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            // Check if guess is in the word
            if (word.indexOf(guess) >= 0){
                System.out.println("Correct guess!");

                // Update wordState with correct letters
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess){
                        wordState.set(i, guess);
                    }
                }

                // Check if player won
                if (!wordState.contains('_')){
                    System.out.print(getHangmanArt(wrongGuess));
                    System.out.println("You win");
                    System.out.println("The word was: " + word);
                    break;
                }
            } else {
                wrongGuess++; // Increase wrong guess count
                System.out.println("Wrong guess");
            }
        }

        // If player loses
        if (wrongGuess >= 6){
            System.out.print(getHangmanArt(wrongGuess));
            System.out.println("Game over!");
            System.out.println("The word was: " + word);
        }

        scanner.close();
    }

    // Returns hangman drawing based on wrong guesses
    static String getHangmanArt(int wrongGuess){
        return switch (wrongGuess){
            case 0 -> """
                   
                   
                   
                   """;
            case 1 -> """
                    o
                   
                   
                   """;
            case 2 -> """
                    o
                    |
                   
                   """;
            case 3 -> """
                    o
                   /|
                   
                   """;
            case 4 -> """
                    o
                   /|\\
                   
                   """;
            case 5 -> """
                    o
                   /|\\
                   /
                   """;
            case 6 -> """
                    o
                   /|\\
                   / \\
                   """;
            default -> "";
        };
    }
}
