package Thread;

public class threads extends Thread
{
    public void run(){
        System.out.println("Thread is running");
        amount++;
        try {
            Thread.sleep(1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Amount from the run method: "+amount);
    }
    static int amount=0;

    public static void main(String[] args) {
        threads th= new threads();
        th.start();
        amount++;

        try {
            Thread.sleep(10);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Outside the thread: "+amount);

    }
}
