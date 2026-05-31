// Write an application that executes two threads. One thread displays "Good Morning"
// every 1000 milliseconds & another thread displays "Good Afternoon" every 3000
// milliseconds. Create the threads by implementing the Runnable interface. [A]

class Thread1 implements Runnable{
    @Override
    public void run(){
        try{
            while(true){
            System.out.println("Good Morning");
            Thread.sleep(1000);
            }
        }catch(InterruptedException e){
            System.out.println("Interrupt : "+e.getMessage());
        }
    }
}

class Thread2 implements Runnable{
    @Override
    public void run(){
        try{
            while(true){
            System.out.println("Good Afternoon");
            Thread.sleep(3000);
            }
        }catch(InterruptedException e){
            System.out.println("Interrupt : "+e.getMessage());
        }
    }
}

public class Main{
    public static void main(String[] args) {
        Thread1 task1 = new Thread1();
        Thread t1 = new Thread(task1);
        t1.start();

        Thread2 task2 = new Thread2();
        Thread t2 = new Thread(task2);
        t2.start();
    }
}