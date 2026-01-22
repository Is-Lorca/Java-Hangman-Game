import java.io.IOException;

public class CleanScreen {
    void clearScreen(){
        //variables
        //get the OS
        String os = System.getProperty("os.name").toLowerCase();
        if (os.contains("win")){
            //for Windows:
            try{
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            }
            catch(InterruptedException interrptEx){
                System.out.println("The process was interrupted");
            }
            catch(IOException ioEx){
                System.out.println("Something went wrong");
            }
        }
        else{
            //for Linux or macOS
            try{
                new ProcessBuilder("sh", "-c","clear").inheritIO().start().waitFor();
            }
            catch(InterruptedException interrptEx){
                System.out.println("The process was interrupted");
            }
            catch(IOException ioEx){
                System.out.println("Something went wrong");
            }
        }
    }
}