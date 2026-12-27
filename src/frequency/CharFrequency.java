package frequency;

import java.util.HashMap;
import java.util.Map;

public class CharFrequency {

    public void charFrequency(){ //

        String name = "uprighttechsolutions";// u=2, p =1

        Map<Character,Integer> charOccur = new HashMap<>();

        char[] ch =   name.toCharArray();
        // char[]ch = {'u','p','r','i','g','h','t','t','e','c','h','s','o','l','u','t','i','o','n','s'};
        //for each

        for (char c:ch){
            charOccur.put(c, charOccur.getOrDefault(c,0)+1);
        }
        System.out.println(charOccur);
    }


}
