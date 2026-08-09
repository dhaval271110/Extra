class MyRunnable implements Runnable{
        public void run(){
        System.out.println(Thread.currentThread().getName());
    }
}

public class RunnableInterface{
    public static void main(String[] args) {
        MyRunnable task = new MyRunnable();
        Thread t1 = new Thread(task);
        t1.start();
    }
}
