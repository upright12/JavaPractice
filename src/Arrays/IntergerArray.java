package Arrays;

import java.util.Arrays;

public class IntergerArray {

    public void IntegerArrayDemo(){

        int [] number = {10, 2,5, 4,6, 8, 10, 14, 13, 14};

        Arrays.sort(number);

        //Arrays.asList(number)
        //System.out.println(number);

//        for(int i = 0; i<=number.length-1; i++){
//            System.out.println(number[i]);
//        }

        // for each loop
        for(int n:number){
            System.out.println(n);
        }
    }




// return
    public static void main(String[] args) {
        IntergerArray obj = new IntergerArray();
        obj.IntegerArrayDemo();
    }


}
