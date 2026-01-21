import java.io.IOException;

public class CleanScreen {
    void clearScreen() throws InterruptedException, IOException{
        //variables
        //get the OS
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")){
            //for Windows:
            new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
        }
        else{
            //for Linux or macOS
            new ProcessBuilder("sh", "-c","clear").inheritIO().start().waitFor();
        }
    }
}