import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManipulation{
    private String filePath = "src" + File.separator + "words" + File.separator + "words.txt";
    public Scanner scanner;
    CheckString checkString = new CheckString();

    public FileManipulation(Scanner scanner){
        this.scanner = scanner;
    }

    //method to create a file with the (default) words to be used at the game -> use only one time
    public void createFile(){
        try(FileWriter writer = new FileWriter(filePath);){
            writer.write("apple\npencil\nanimal\nball\nbear\n");
            writer.write("birthday\ncake\nchildren\nchicken\nduck\n");
            writer.write("fish\nfloor\ngarden\nglass\nhorse\n");
            writer.write("letter\nmorning\nmother\nnight\npicture\nrabbit\n");
            writer.write("\nUser:\n");
        }
        catch(FileNotFoundException fNFoundEx){
            System.out.println("File not found");
        }
        catch(IOException ioEx){
            System.out.println("Something went wrong");
        }
    }
    
    //method to create an array of the words inside the file
    public ArrayList<String> wordsArray(){
        //variables
        ArrayList<String> lines = new ArrayList<>();
        String line;

        //read all the lines in the file
        try(BufferedReader reader = new BufferedReader(new FileReader(filePath))){
            while((line = reader.readLine()) != null){
                lines.add(line);
            }
        }
        catch(FileNotFoundException fNFoundEx){
            System.out.println("File not found");
        }
        catch(IOException ioEx){
            System.out.println("Something went wrong");
        }
        
        return lines;
    }

    //method to find the User field 
    public int userWordsField(ArrayList<String> lines){
        //search "User:" -> userIndex will be 22 (in this version)
        for(int i = 0; i<lines.size(); i++){
            if(lines.get(i).trim().equalsIgnoreCase("User:")){
                return i;
            }
        }
        return -1;
    }

    //method to the user enter their own words
    public ArrayList<String> userEnterWords(){
        //varibles
        String word;
        boolean check;
        ArrayList<String> newWords = new ArrayList<>();

        System.out.println("Enter the words you wish to add (send exit to stop):");
        while(true){
            word = scanner.nextLine().trim().toLowerCase();
            check = checkString.symbolsAndNumbers(word);
            if(check == true){
                System.out.println("Just letters, no symbols or numbers");
                continue;
            }
            else if(word.equals("exit")){
                break;
            }
            else if(!word.isEmpty()){
                newWords.add(word);
                System.out.println("\nWord added!\n");
            }
        }

        return newWords;
    }

    //method to wrap the default words with the new 
    public ArrayList<String> newWordsArray(ArrayList<String> newWords){
        //variables
        ArrayList<String> wordsDefault = wordsArray();
        int userIndex = userWordsField(wordsDefault), userField;

        newWords = listUpdate(newWords, wordsDefault);
        //set the right place to add the new words
        userField = userIndex + 1;
        
        //add the new words at the array
        wordsDefault.addAll(userField, newWords);

        return wordsDefault;
    }

    //check if any word in newWords already exist in wordsDefault
    public ArrayList<String> listUpdate(ArrayList<String> userWords, ArrayList<String> defaultWords){
        //variables
        boolean equals;
        ArrayList<String> filtered = new ArrayList<>();
        
        for(String word : userWords){
            equals = false;

            for(String prime : defaultWords){
                if(prime.equalsIgnoreCase(word)){
                    equals = true;
                    break;
                }
            }
            if(!equals){
                filtered.add(word);
            }

        }
        return filtered;
    }
    public ArrayList<String> playableWords(ArrayList<String> wordsList){
        //variables
        ArrayList<String> playableWords = new ArrayList<>();

        //remove \n and the "User:"
        for(String word: wordsList){
            if(word != null && !word.isBlank() && !word.equalsIgnoreCase("User:")){
                playableWords.add(word);
            }
        }

        return playableWords;
    }

}
