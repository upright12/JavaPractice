package Arrays;

import java.util.Arrays;

public class StringArray {

    public void sortSringArray(){
        String [] name = {"Masud", "Samin", "Hridoy"};
        Arrays.sort(name);
        for(int j = 0; j<=name.length-1; j++){
            System.out.println(name[j]);
        }
    }

    public static String[] createStringArray() {

        String[] names = {"John", "Mike", "Sara", "David"};

        return names;
    }

    public static void main(String[] args) {

//     Integer[]number =    createArray(10);
//        System.out.println(Arrays.toString(number));
//
//
//        String [] allNames = createStringArray();
//        System.out.println(Arrays.toString(allNames));

    }


}
