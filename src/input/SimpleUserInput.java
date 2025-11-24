package input;

import java.util.Scanner;

public class SimpleUserInput {
    public static void userInput() {
        Scanner nameInput = new Scanner(System.in);
        IO.println("Enter your First name");

        String username = nameInput.nextLine();
        IO.println("Your Name is: " + username);
    }

    public static void main(String[] args){
        userInput();
    }
}
