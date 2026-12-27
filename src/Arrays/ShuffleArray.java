package Arrays;

import java.util.Arrays;
import java.util.Random;

public class ShuffleArray {

    public static void arrayShuffle(){
        int [] number = {1,3, 5, 7, 9, 11};

        for (int i = 0; i <number.length;i++){
            Random r = new Random();

            int randomIndex =    r.nextInt(number.length);
            int temp = number[0];
            number[i]= number[randomIndex];
            number[randomIndex] = temp;
        }
        System.out.println(Arrays.toString(number));
    }
}
