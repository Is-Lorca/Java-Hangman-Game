import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManipulation extends CheckString{
    private String filePath = "src\\words\\words.txt";
    Scanner scanner = new Scanner(System.in);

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
    public int userWordsField(){
        //variables
        ArrayList<String> lines;
        int userIndex;
        
        lines = wordsArray();

        //search "User:" -> userIndex will be 22
        userIndex = -1;
        for(int i = 0; i<lines.size(); i++){
            if(lines.get(i).trim().equalsIgnoreCase("User:")){
                userIndex = i;
                break;
            }
        }
        if(userIndex == -1){
            System.out.println("User index not found");
        }
        return userIndex;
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
            check = symbolsAndNumbers(word);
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
        int userIndex = userWordsField(), userField;
        ArrayList<String> wordsDefault = wordsArray();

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
        boolean equals = false;
        ArrayList<String> filtered = new ArrayList<>();
        
        for(String word : userWords){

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

}
