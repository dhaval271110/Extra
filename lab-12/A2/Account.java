// Write a program to create Account class, which is representing a bank account where
// we can deposit and withdraw money. If user need to withdraw money which exceed
// our minimum bank balance then it will not be allowed, and will throw
// InSufficientFundException(Custom Exception). Handle above exception and display
// proper error message. [A]

import java.util.Scanner;

class InSufficientFundException extends Exception{
    public InSufficientFundException(String message){
        super(message);
    }
}

class Account{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int balance = 5000;
        System.out.println("Enter 1 for Deposit And 2 for Widraw : ");
        int choice = sc.nextInt();

        switch(choice){
            case 1:
                System.out.println("Enter how many rupees you want to deposite : ");
                int dep = sc.nextInt();
                balance+=dep;
                System.out.println("New balance: " + balance);
                break;
            case 2:
                System.out.println("Enter how many rupees you want to widraw : ");
                int wid = sc.nextInt();
                try{
                if((balance-wid)>=500){
                    balance-=wid;
                    System.out.println("Remaining balance: " + balance);
                }else{
                    throw new InSufficientFundException("Minimum balance shoud be 500");
                }
                }catch(InSufficientFundException e){
                    System.out.println(e.getMessage());
                }
                break;
        }
        sc.close();
    }
}