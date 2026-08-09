package advance_java.threads;

class Greet extends Thread{
    public void run(){
        for(int i = 0; i < 10; i++){
            System.out.println("Hello " + i);
            try{
                Thread.sleep(10);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        }
    }
}

class Exit extends Thread{
    public void run(){
        for(int i = 0; i < 10; i++){
            System.out.println("Bye " + i);
            try{
                Thread.sleep(10);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        }
    }
}

class Wait implements Runnable{
    public void run(){
        for(int i = 0; i < 10; i++){
            System.out.println("Waiting " + i);
            try{
                Thread.sleep(10);
            } catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        }
    }
}

class Open implements Runnable{
    public void run(){
        for(int i = 0; i < 10; i++){
            System.out.println("Opening " + i);
        }
    }
}

class Counter{
    int count;
    public synchronized void increment(){
        count++;
    }
}

public class Root{
    public static void main(String[] args) throws InterruptedException{
        //        Greet gt = new Greet();
        //        Exit et = new Exit();
        //        Wait wt = new Wait();
        //        et.setPriority(Thread.MAX_PRIORITY);
        //        gt.setPriority(Thread.MIN_PRIORITY);
        //        gt.start();
        //        et.start();
        //        wt.run();

        //        Runnable on = () -> {
        //            System.out.println("Opening");
        //        };
        //        on.run();

        Counter count = new Counter();
        Runnable r1 = () -> {
            for(int i = 0; i < 1000; i++){
                count.increment();
            }
        };
        Runnable r2 = () -> {
            for(int i = 0; i < 1000; i++){
                count.increment();
            }
        };
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(count.count);
    }
}