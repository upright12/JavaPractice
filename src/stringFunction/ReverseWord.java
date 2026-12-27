package stringFunction;

public class ReverseWord {

    public static void revWords(){
    String words = "This is a mentoring session";
    // session mentoring a is This

    String [] wordsArray =    words.split(" ");
    // "This", "is", "a", "mentoring", "session"
    String reverse = "";

     for (int i = wordsArray.length-1; i>=0; i--){
        reverse =    reverse+wordsArray[i]+" ";
    }
        System.out.println(reverse);

}

}
