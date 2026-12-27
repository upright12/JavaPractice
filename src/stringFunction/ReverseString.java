package stringFunction;

public class ReverseString {

    public void stringReverse(){
        String name = "Bashir"; // rihsaB
        int myNameLength = name.length();
        System.out.println(myNameLength);

      char firstLetter =    name.charAt(0);
        System.out.println(firstLetter);

     char lastLetter = name.charAt(name.length()-1);
        System.out.println(lastLetter);

        for(int i = name.length()-1; i>=0; i--){
            System.out.print(name.charAt(i)); // rihsaB
        }


    }

    public void StringRev(){ // mom, dad, level, kayak, madam,
        String name = "Hridoy";
        String temp = ""; // hridoy
      //  System.out.println(name.charAt(5)); // 5(1st loop), 4(2nd loop), 3, 2, 1, 0
        for (int i = 5; i>=0;i--){ //1st loop
            temp = temp+name.charAt(i);// yod....
        }
        //System.out.println(rev);
    if (name.equalsIgnoreCase(temp) ){
        System.out.println("This is palindrome");
    }
else {
        System.out.println( "this is not palindrome");
    }
    }


    // 1-10 number er sum 1+2+3+4+5+6+7+8+9+10
// int = 0, String = "", float = 0.00
    public void sumSerialNumbers(){
        int sum = 0;

        for (int i = 1; i<=10; i++){
            sum = sum+i;
        }
        System.out.println(sum);
    }

    public void sumRandomNumber(){
        // 10, 15, 30, 40, 45, 60
      int []arrNumbers = {10, 15, 30, 40, 45, 60} ;
      int sum = 0;
        for (int i = 0; i <=arrNumbers.length-1; i++){
         sum =   sum+arrNumbers[i];

        }
        System.out.println(sum);
    }

    // even odd number, sum of even number, sum of odd number
    // 1-10 which number are even,
    // 1-10 which numbers are odd
    // 1-10 find the sum of even number
    // 1-10 find the sum of odd numbers
    public void evenOdd(){

    }




    public static void main(String[] args) {
        ReverseString obj = new ReverseString();
       // obj.stringReverse();
       // obj.StringRev();
       // obj.sumSerialNumbers();
        obj.sumRandomNumber();
    }
}
