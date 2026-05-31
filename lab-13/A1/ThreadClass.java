// Write a java Multithread program [A]
// i. Using Thread class.
// ii. Using Runnable Interface

class MyThread extends Thread{
    public void run(){
        System.out.println("Thread Running "+Thread.currentThread().getName());
    }
}

public class ThreadClass{
    public static void main(String[] args) {
        MyThread t1 = new MyThread();
        t1.start();
    }
}