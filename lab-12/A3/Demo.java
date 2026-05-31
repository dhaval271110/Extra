// Write a program to create a custom exception named AgeException, get the age of
// the user from command prompt (terminal) and if age is less than 18 it should throw
// AgeException, also handle this exception in main method. [A]

import java.util.Scanner;

class AgeException extends Exception{
    public AgeException(String message){
        super(message);
    }
}

public class Demo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        try{
            if(age<18){
                throw new AgeException("Age should be greater than or equal to 18.");
            }else{
                System.out.println("You are authorize to give vote!");
            }
        }catch(AgeException e){
            System.out.println(e.getMessage());
        } 
        sc.close();    
    }
}