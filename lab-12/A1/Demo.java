// Write a program to demonstrate Arithmetic Exception and ArrayIndexOutOfBounds
// Exception using try-catch block. [A]

public class Demo{
    public static void main(String[] args) {
        try{
            int result = 100/0;
            System.out.println("Result is"  + result);
        }catch(ArithmeticException e){
            System.out.println("Cannot divide by 0");
        }

        int[] arr = {1,2,3};

        try{
            System.out.println("Element at index 3 is : " + arr[3]);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array index of bounds");
        }
    }
}