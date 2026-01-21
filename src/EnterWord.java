import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class EnterWord {
    
    //method to create a file with the words to be used at the game -> use only one time
    public void createFile(){
        try(FileWriter writer = new FileWriter("src\\words\\words.txt")){
            
        }
        catch(FileNotFoundException fNFoundEx){
            System.out.println("File not found");
        }
        catch(IOException ioEx){
            System.out.println("Something went wrong");
        }
    }
    
}
