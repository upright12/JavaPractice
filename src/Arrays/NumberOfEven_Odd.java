package Arrays;

public class NumberOfEven_Odd {

    public static void numberofEven_Odd(){

        int [] arr= {10, 15, 20, 25, 30, 35, 40};
        //  System.out.println(arr.length);
        int numberOfEven = 0;
        int numberOfOdd = 0;

//        for(int i = 0; i<=6; i++){
//
//        if( arr[i]%2==0){
//            numberOfEven++; //2
//        }
//        else {
//            numberOfOdd++; //2
//        }
//        }


        //for each
        for(int i:arr){
            if( i%2==0){
                numberOfEven++; //4
            }

            else {
                numberOfOdd++; //3
            }
        }
        System.out.println(numberOfEven);
        System.out.println(numberOfOdd);

    }
}
