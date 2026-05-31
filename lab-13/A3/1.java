// Write a program to create two threads, one thread will print odd numbers and second
// thread will print even numbers between 1 to 20 numbers. [A]

class Thread1 implements Runnable{
    @Override
    public void run(){
        int i = 1;
        System.out.println("---Odd Numbers---");
        try{
            while(i<=20){
                System.out.println(i);
                i+=2;
                Thread.sleep(1000);
            } 
        } catch(InterruptedException e){
            System.out.println("Inturrupted : "+e.getMessage());
        }
    }
}

class Thread2 implements Runnable{
    @Override
    public void run(){
        int i = 2;
        System.out.println("---Even Numbers---");
        try{
            while(i<=20){
                System.out.println(i);
                i+=2;
                Thread.sleep(2000);
            } 
        } catch(InterruptedException e){
            System.out.println("Inturrupted : "+e.getMessage());
        }
    }
}

public class Main{
    public static void main(String[] args) {
        
    }
}