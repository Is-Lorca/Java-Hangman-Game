public class CheckString {
    public boolean symbolsAndNumbers(String word){
        //if word is empty, return false
        if(word == null) return false;
        
        //for each character in the word, the program will check if it is not a letter.
        for(int i =0; i<word.length(); i++){
            char c = word.charAt(i);
            //if any character is not a letter, it will return true
            if(!Character.isLetter(c)){
                return true;
            }
        }
        //if it doesn't exist, it returns false.
        return false;
    }
}
