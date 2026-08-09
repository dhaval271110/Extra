class PrintEven{
    int counter = 0;
    public synchronized void printEven() throws Exception{
        System.out.println("counter = "+counter);
        if(counter!=0){

                wait();    
            }
            System.out.println("Even = "+counter);
            counter++;
            notifyAll();
            
    }

    public synchronized void printOdd() throws Exception{
            wait();
            System.out.println("Odd = "+counter);
            counter++;
            notifyAll();
    }
}


class DemoWaitThread implements Runnable{
    boolean isEven;
    int counter = 0;
    String tName = "";
    PrintEven pe ;
    Thread t;
    public DemoWaitThread(PrintEven pe, String tName, boolean isEven){
        this.isEven = isEven;
        this.tName = tName;
        t = new Thread(this);
        this.pe = pe;
        
        t.start();
     
    }
    @Override
    public void run() {
        System.out.println("asdf");
        while(true){
            if(isEven){
                try {
                    pe.printEven();
                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
            else{
                try {
                    pe.printOdd();
                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                }
            }
            
    }
    }

    
}

public class DemoWaitNotify {
    public static void main(String[] args){
        PrintEven pe = new PrintEven();
        DemoWaitThread dwt2 = new DemoWaitThread(pe,"Odd = ",true);
        DemoWaitThread dwt1 = new DemoWaitThread(pe,"Odd = ",false);
        


    }    
}
