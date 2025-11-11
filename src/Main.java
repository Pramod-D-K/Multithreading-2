
class runnableClass implements Runnable{
    @Override
    public void run(){
        for (int i=0;i<5;i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("runnableClass is running and value is "+i);
            Thread.yield();
        }
    }
}
class threadClass extends Thread{

    public void run(){
        for (int i=0;i<5;i++){
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("threadClass is running and value is "+i);
        }
    }
}
public class Main {
    public static void main(String[] args) throws InterruptedException{

        Thread interfaceThread=new Thread( new runnableClass());
        Thread classThread= new Thread(new threadClass());

        interfaceThread.start();
        interfaceThread.setPriority(10);
        interfaceThread.join();
        classThread.start();
        classThread.setPriority(1);
        System.out.println(classThread.isAlive());
        classThread.join();
        System.out.println(classThread.isAlive());




        for (int i=0;i<5;i++){
            Thread.sleep(1000);
            System.out.println("Main is running and value is "+i);
        }
    }
}



