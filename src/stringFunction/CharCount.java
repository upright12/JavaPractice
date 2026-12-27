package stringFunction;

public class CharCount {

    public static void charCount(){
        String sentence = "We are in Java Practice Class";

        System.out.println( sentence.length());
    }

    public static void spaceRemove(){
        String sentence = "We are in Java Practice Class";
        String newSentence =   sentence.replace(" ", "");
        System.out.println(newSentence);
        int countCharWithoutSpace =   newSentence.length();
        System.out.println(countCharWithoutSpace);
    }
}
