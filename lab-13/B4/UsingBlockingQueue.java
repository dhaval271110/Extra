// Write a program to implement the solution to producer consumer problem in Java. [B]

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class UsingBlockingQueue{
    public static void main(String[] args) {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(10);
        
        Runnable Producer=()->{
            try{
                int value = 0;
                while (true) {
                    System.out.println("Producing : "+value);
                    queue.put(value++);
                    Thread.sleep(500);
                }
            }catch(InterruptedException e){
                System.out.println("Interrupted : "+e.getMessage());
            }
        };

        Runnable Consumer=()->{
            try{
                    while (true) {
                    Integer value = queue.take();
                    System.out.println("Consuming : "+value);
                    Thread.sleep(1000);
                }
            }
            catch(InterruptedException e){
                System.out.println("Interrupted : "+e.getMessage());
            }
        };

        new Thread(Producer).start();
        new Thread(Consumer).start();
    }
}