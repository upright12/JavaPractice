package Arrays;

public class MinArray {


    public void minArray(){
        int[] numbers = {5, 2, 9, 1, 7};

        int min = numbers[0];

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }

        System.out.println(min); // 1
    }
    }

