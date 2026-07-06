package isc;

import java.io.InputStream;
import java.util.Scanner;

public class Menu {
    private final Scanner scanner;

    public Menu() {
        this(System.in);
    }

    public Menu(InputStream inputStream) {
        this.scanner = new Scanner(inputStream);
    }

    public String getUserInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    // TODO (students):
    // Expand menu text/options if the paper brief asks for more actions.
    public void displayMenu() {
        System.out.println("1. Start Game");
        System.out.println("2. Exit");
    }

    // TODO (students):
    // Add name validation rules from the paper handout if needed.
    public String getPlayerName() {
        return getUserInput("Enter your name: ");
    }


    // Keep this robust: reject invalid and out-of-range input safely.
    public int getUserChoice() {
        while(true){
            displayMenu();
            String input = getUserInput("Enter your choice: ");
            
            if(input.equals("1")){
                return 1;
            }

            else if(input.equals("2")){
                return 2;
            }

            else{
                System.out.println("Invalid entry. Please try again.");
            }
        }
    }

    // TODO (students):
    // Keep this as a blocking prompt between turns.
    public void continueGame() {
        System.out.println("Press Enter to continue...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
    }


    // Validate replay response based on paper instructions.
    public boolean askToPlayAgain() {
        while(true){
            String input = getUserInput("Play again? (y/n): ");
            
            if(input.equalsIgnoreCase("y")){
                return true;
            }

            else if(input.equalsIgnoreCase("n")){
                return false;
            }
            
            else{
                System.out.println("Invalid entry. Please try again.");
            }
        }
    }

}
