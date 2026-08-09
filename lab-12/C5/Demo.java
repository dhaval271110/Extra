// Write a program in java if number is less than 10 and greater than 50, it generate the
// exception out of range. Else it displays the square of number. [C]

import java.util.Scanner;

class OutOfRange extends Exception{
    public OutOfRange(String message){
        super(message);
    }
}

public class Demo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        try{
            if(num<10 && num>50){
                throw new OutOfRange("Enter number between 10 and 50");
            }else{
                int Square = num*num;
                System.out.println("Square of "+num+" is : "+Square);
            }
        }catch(OutOfRange e){
            System.out.println(e.getMessage());
        } 
        sc.close();    
    }
}