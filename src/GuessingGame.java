import java.util.Random;
import java.util.Scanner;

public class GuessingGame {
    public static void main(String[] args){
        GuessingGame game = new GuessingGame();
        do {
            int number = game.numGen();
            int choice = 0;
            int choiceCount = 0;
            while (choice != number) {
                choice = game.getGuess();
                String check = game.checkGuess(number, choice);
                System.out.println(check);
                choiceCount++;
            }
            System.out.println("Player made " + choiceCount + " guesses.");
        } while(game.replay());
    }

    public int numGen() {
        int rand = new Random().nextInt(100) + 1;
        return rand;
    }

    public int getGuess() {
        Scanner input = new Scanner(System.in);
        while (true) {
            System.out.println("Enter Guess Number: ");
            int playerChoice;
            try {
                playerChoice = input.nextInt();
                return playerChoice;
            } catch (Exception e) {
                System.out.println("Number expected.");
                input.nextLine();
            }
        }
    }


    public String checkGuess(int number, int choice) {
        if (number == choice) {
            return "You guessed the number!";
        } else if (number > choice) {
            return "Too low. Try again!";
        } else {
            return "Too high. Try again!";
        }
    }

    public boolean replay() {
        System.out.println("Do you want to continue playing?");
        Scanner input = new Scanner(System.in);
        do {
            String playerInput = input.nextLine();

            if (playerInput.equalsIgnoreCase("yes")) {
                return true;
            } else if (playerInput.equalsIgnoreCase("no")) {
                return false;
            } else {
                System.out.println("Please enter yes or no.");
            }
        } while (true);
    }
}