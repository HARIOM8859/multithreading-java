class mythread1 extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }
}

public class ThreadClass {
    public static void main(String[] args) {
//        start();
//        run();
//        getName();
//        setName();
//        setPriority();
        System.out.println(Thread.currentThread().getName());
        Thread t = Thread.currentThread();
        t.setName("HariomThread");
        //Changed the thread name to HariomThread...
        System.out.println(Thread.currentThread().getName());

        mythread1 m = new mythread1();
        m.start();
    }
}
