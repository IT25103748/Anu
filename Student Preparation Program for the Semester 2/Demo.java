public class Demo {
    public static void main(String[] args) {

        EvenOddNumber obj = new EvenOddNumber();


        int number = 7;

        if (obj.findEvenOrOdd(number)) {
            System.out.println(number + " is Even");
        } else {
            System.out.println(number + " is Odd");
        }
    }
}