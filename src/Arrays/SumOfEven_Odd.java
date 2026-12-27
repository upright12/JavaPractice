package Arrays;

public class SumOfEven_Odd {

    public void sumOfEvenNumber(){
        int [] arr= {10, 15, 20, 25, 30, 35, 40};
        int sumOfEven = 0;

        for(int i = 0; i<=6; i++){
            if(arr[i]%2==0){
                sumOfEven   = sumOfEven + arr[i];
            }
        }

    }
}
