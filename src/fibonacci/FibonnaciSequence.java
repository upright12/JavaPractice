package fibonacci;

public class FibonnaciSequence {

    public void fibonacciSequence(){  // 1, 2, 3, 5, 8, 13, 21,34
        int firstNumber = 1;
        int secondNumber = 2;
        int thirdNumber = 0;

        for (int i = 20; i<=30; i++){
            thirdNumber = firstNumber + secondNumber;
            firstNumber = secondNumber;
            secondNumber = thirdNumber;
            System.out.println(thirdNumber);// 3, 5,
        }

    }
}
