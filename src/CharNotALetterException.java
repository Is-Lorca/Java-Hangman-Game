public class CharNotALetterException extends RuntimeException{
    public CharNotALetterException(){
        super("Input is not a letter. Enter valid character");
    }
}
