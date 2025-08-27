import java.util.Scanner;

public class Generator {
    Alphabet alphabet;
    public static Scanner keyboard;

    public Generator(Scanner scanner) {
        keyboard = scanner;
    }

    public Generator(boolean IncludeUpper, boolean IncludeLower, boolean IncludeNum, boolean IncludeSym) {
        alphabet = new Alphabet(IncludeUpper, IncludeLower, IncludeNum, IncludeSym);
    }

    public void mainLoop() {
        System.out.println("Welcome to Shom Password Services :)");
        printMenu();

        String userOption = "-1";

        while (!userOption.equals("4")) {

            userOption = keyboard.next();

            switch (userOption) {
                case "1" -> {
                    requestPassword();
                    printMenu();
                }
                case "2" -> {
                    checkPassword();
                    printMenu();
                }
                case "3" -> {
                    printUsefulInfo();
                    printMenu();
                }
                case "4" -> printQuitMessage();
                default -> {
                    System.out.println();
                    System.out.println("Kindly select one of the available commands");
                    printMenu();
                }
            }
        }
    }

    public Password GeneratePassword(int length) {
        final StringBuilder pass = new StringBuilder("");

        final int alphabetLength = alphabet.getAlphabet().length();

        int max = alphabetLength - 1;
        int min = 0;
        int range = max - min + 1;

        for (int i = 0; i < length; i++) {
            int index = (int) (Math.random() * range) + min;
            pass.append(alphabet.getAlphabet().charAt(index));
        }

        return new Password(pass.toString());
    }

    private void printUsefulInfo() {
        System.out.println();
        System.out.println("Use a minimum password length of 8 or more characters if permitted");
        System.out.println("Include lowercase and uppercase alphabetic characters, numbers and symbols if permitted");
        System.out.println("Generate passwords randomly where feasible");
        System.out.println("Avoid using the same password twice (e.g., across multiple user accounts and/or software systems)");
        System.out.println("Avoid character repetition, keyboard patterns, dictionary words, letter or number sequences," +
                "\nusernames, relative or pet names, romantic links (current or past) " +
                "and biographical information (e.g., ID numbers, ancestors' names or dates).");
        System.out.println("Avoid using information that the user's colleagues and/or " +
                "acquaintances might know to be associated with the user");
        System.out.println("Do not use passwords which consist wholly of any simple combination of the aforementioned weak components");
    }

    private void requestPassword() {
        boolean IncludeUpper = false;
        boolean IncludeLower = false;
        boolean IncludeNum = false;
        boolean IncludeSym = false;

        System.out.println();
        System.out.println("Hello, welcome to the Password Generator :) answer"
                + " the following questions by Yes or No \n");

        keyboard.nextLine(); // consume any leftover newline

        System.out.println("Do you want Lowercase letters \"abcd...\" to be used? ");
        String input = keyboard.nextLine();
        if (isInclude(input)) IncludeLower = true;

        System.out.println("Do you want Uppercase letters \"ABCD...\" to be used? ");
        input = keyboard.nextLine();
        if (isInclude(input)) IncludeUpper = true;

        System.out.println("Do you want Numbers \"1234...\" to be used? ");
        input = keyboard.nextLine();
        if (isInclude(input)) IncludeNum = true;

        System.out.println("Do you want Symbols \"!@#$...\" to be used? ");
        input = keyboard.nextLine();
        if (isInclude(input)) IncludeSym = true;

        // Check if at least one character type is selected
        if (!IncludeUpper && !IncludeLower && !IncludeNum && !IncludeSym) {
            System.out.println("You must select at least one character type. Please try again.");
            requestPassword(); // Retry
            return;
        }

        System.out.println("Great! Now enter the length of the password");
        int length = keyboard.nextInt();

        if (length <= 0) {
            System.out.println("Password length must be greater than 0. Please try again.");
            requestPassword(); // Retry
            return;
        }

        final Generator generator = new Generator(IncludeUpper, IncludeLower, IncludeNum, IncludeSym);
        final Password password = generator.GeneratePassword(length);

        System.out.println("Your generated password -> " + password);
    }

    private boolean isInclude(String Input) {
        return Input.equalsIgnoreCase("yes") || Input.equalsIgnoreCase("y");
    }

    private void checkPassword() {
        System.out.print("\nEnter your password:");
        keyboard.nextLine(); // consume any leftover newline
        String input = keyboard.nextLine();

        final Password p = new Password(input);
        System.out.println(p.calculateScore());
    }

    private void printMenu() {
        System.out.println();
        System.out.println("Enter 1 - Password Generator");
        System.out.println("Enter 2 - Password Strength Check");
        System.out.println("Enter 3 - Useful Information");
        System.out.println("Enter 4 - Quit");
        System.out.print("Choice:");
    }

    private void printQuitMessage() {
        System.out.println("Closing the program bye bye!");
    }
}