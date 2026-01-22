import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    static CleanScreen clearScreen = new CleanScreen();
    static FileManipulation file = new FileManipulation(); 
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    public static void main(String[] args) {
        //variables
        int userChoice = 0;
        String anyKey;
        ArrayList<String> wordsArray;

        //welcome message
        welcome();
        
        while(userChoice != 4){

            //get user choice:
            System.out.println("1 - Play with Default words");
            System.out.println("2 - Add your own words");
            System.out.println("3 - How to Play");
            System.out.println("4 - Quit");
        
            try{
                userChoice = scanner.nextInt();
            }
            catch(InputMismatchException inputMisEx){
                System.out.println("\nYou need to enter a number");
                scanner.nextLine();
            }
            catch(NoSuchElementException nSElemEx){
                System.out.println("\nRequested element doesn't exist");
                scanner.nextLine();
            }

            switch(userChoice){
                //1 - Add user's own words
                case 1 ->{
                    wordsArray = file.wordsArray();
                    coreGame(wordsArray);
                }
                //2 - start playing (with default words only) 
                case 2 -> {
                    addWords();
                }
                case 3 -> {
                    rules();
                }
                //4 - quit
                case 4 -> {
                    break;
                }
                default ->{
                    System.out.println("Please enter a valid option\n");
                    System.out.println("Press any key then Enter to return");
                    anyKey = scanner.nextLine();
                    clearScreen.clearScreen();
                }
            }
            
        }
        //goodbye message -> main
        System.out.print("\nThank you for playing!");
    }
    static void welcome(){
        String title = "Hangman Game";
        System.out.println("=".repeat(30));
        System.out.println();
        System.out.printf("%21s\n", title);
        System.out.println();
        System.out.println("=".repeat(30));
        System.out.println();
    }
    static void rules(){
        clearScreen.clearScreen();
        System.out.println();
        System.out.println("You need to guess a letter by attempt.");
        System.out.println("Each wrong guess take 1 attempt, you have 6 attempts.");
        System.out.println("If you get the word correctly, you won!");
        System.out.println("You can, also, add your own words, choosing to play with\nonly them or the default ones too.");
        System.out.println();
    }
    static void addWords(){
        clearScreen.clearScreen();
        //variables
        boolean keepPlaying;
        int choice;
        ArrayList<String> userWords, wordsToUse;
        
        userWords = file.userEnterWords();
        clearScreen.clearScreen();

        System.out.println("Do you want to play only with your own words or along with the default ones?");
        //User play with his own words only
        System.out.println("1 - Only mine");
        //User play with default AND own words
        System.out.println("2 - Default and mine");
        while(true){
            try{
                choice = scanner.nextInt();
                if(choice != 1 && choice != 2){
                    System.out.println("You need to choose 1 or 2.");
                    continue;
                }
                break;
            }
            catch(InputMismatchException inputMisEx){
                System.out.println("\nYou need to enter a number");
                scanner.nextLine();
            }
            catch(NoSuchElementException nSElemEx){
                System.out.println("\nRequested element doesn't exist");
                scanner.nextLine();
            }
        }
        //ternary operator: if choice = 1, use userwords : (else) use file.newWordsArray(userWords)
        wordsToUse = (choice == 1) ? userWords: file.newWordsArray(userWords);
        keepPlaying = true;

        while(keepPlaying){
            coreGame(wordsToUse);
            
            System.out.println("Do you want to keep playing with the same words?");
            System.out.println("1 - Keep playing");
            System.out.println("2 - Exit");
            while(true){
                try{
                    choice = scanner.nextInt();
                    if(choice != 1 && choice != 2){
                        System.out.println("You need to choose 1 or 2.");
                        continue;
                    }
                    break;
                }
                catch(InputMismatchException inputMisEx){
                System.out.println("\nYou need to enter a number");
                scanner.nextLine();
                }
                catch(NoSuchElementException nSElemEx){
                    System.out.println("\nRequested element doesn't exist");
                    scanner.nextLine();
                }
            }
            if(choice == 2){
                keepPlaying = false;
            }
        }
    }
    static void coreGame(ArrayList<String> wordsArray){
        clearScreen.clearScreen();
        //variables
        int index, wrongs = 0;
        String word, anyKey;
        char guess;
        ArrayList<Character> secretWord, wrongLetter = new ArrayList<>();

        //remove the \n and the "User:" from the Array
        wordsArray.remove(22);
        wordsArray.remove(21);

        //bound 22 (exclusive) because we remove the User field and the \n before it-default have 22 words
        index = random.nextInt(0, 22);
        //get the word
        word = wordsArray.get(index).toUpperCase();
        
        secretWord = underlineArray(word);
        
        //get the User guess - Only one character
        do{
            //display the _ array list to the user 
            for(char character : secretWord){
                System.out.print(character + " ");
            }
            System.out.println();
            while(true){
                System.out.println();
                System.out.println("Wrong letters: " + wrongLetter);
                System.out.printf("Attempts available: %d", (6-wrongs));
                System.out.print("\nEnter a letter to guess: ");
                try{
                    guess = scanner.next().toUpperCase().charAt(0);
                    if(!Character.isLetter(guess)){
                        throw new CharNotALetterException();
                    }
                    else if (wrongLetter.contains(guess)){
                        System.out.println("\nYou already tried this letter\nIt doesn't exist in the word");
                        continue;
                    }
                    break;
                }
                catch(CharNotALetterException charNLetterEx){
                    System.out.println(charNLetterEx.getMessage());
                    scanner.nextLine();
                }
                catch(NoSuchElementException noElemEx){
                    System.out.println("\nElement doesn't exists");
                    scanner.nextLine();
                }
                catch(IndexOutOfBoundsException indOutBoundEx){
                    System.out.println("\nIndex out of range");
                    scanner.nextLine();
                }
            }
            //if right (it exists in the word) - replace the _ by the letter
            if(word.indexOf(guess) >= 0){
                clearScreen.clearScreen();
                System.out.println("Right guess!\n");
                for(int i = 0; i<word.length(); i++){
                    if(word.charAt(i) == guess){
                        secretWord.set(i, guess);
                    }
                }
                System.out.println();
                System.out.println(stickman(wrongs));
            }
            //if wrong - show one part of the stickman
            else{
                clearScreen.clearScreen();
                wrongLetter.add(guess);
                System.out.printf("%s is not in the word\n", guess);
                wrongs++;
                System.out.println();
                System.out.println(stickman(wrongs));
            }
        }while(secretWord.contains('_')&& wrongs < 6);
        clearScreen.clearScreen();
        if(wrongs < 6){
            scanner.nextLine();
            System.out.println();
            System.out.println("*".repeat(26));
            System.out.println("Congratulations! You won!");
            System.out.printf("%7s was the word!\n", word);
            System.out.println("*".repeat(26));
            System.out.println();
            System.out.println("Enter any key and Enter to return to menu");
            anyKey = scanner.nextLine();
        }
        else{
            scanner.nextLine();
            System.out.println();
            System.out.println(stickman(wrongs));
            System.out.println("Sorry, you lost!");
            System.out.printf("%s was the word.\n", word);
            System.out.println("Enter any key and Enter to return to menu");
            anyKey = scanner.nextLine();
        }
        clearScreen.clearScreen();
    }
    static ArrayList<Character> underlineArray(String word){
        ArrayList<Character> list = new ArrayList<>();

        //create an Array List of _ in the size of the word
        for(int i = 0; i<word.length(); i++){
            list.add('_');
        }

        return list;
    }
    //ANSI art of "hangman"
    static String stickman(int wrongAttempts){
        String wrong0 = """
                


                        """;
        String wrong1 = """
                        O


                        """;
        String wrong2 = """
                        O
                        |

                        """;
        String wrong3 = """
                        O
                        |
                       |
                        """;
        String wrong4 = """
                        O
                        |
                       | |
                        """;
        String wrong5 = """
                        O
                       /|
                       | |
                        """;
        String wrong6 = """
                        O
                       /|V
                       | |
                        """;
        
        return switch(wrongAttempts){
            case 1 -> wrong1;
            case 2 -> wrong2;
            case 3 -> wrong3;
            case 4 -> wrong4;
            case 5 -> wrong5;
            case 6 -> wrong6;
            default -> wrong0;
        };
    }
}
