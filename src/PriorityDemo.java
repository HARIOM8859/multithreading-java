class Mythread2 extends Thread{
    @Override
    public void run() {
        System.out.println(Thread.currentThread().getPriority());
    }
}

public class PriorityDemo {
    public static void main(String[] args) {
        Mythread2 m = new Mythread2();
        System.out.println(Thread.currentThread().getName());
        Thread t = Thread.currentThread();
        t.setName("ChangedThreadName");
        System.out.println(Thread.currentThread().getName());
        t.setPriority(Thread.MAX_PRIORITY);
        System.out.println(Thread.currentThread().getPriority());
        m.setPriority(Thread.MIN_PRIORITY);
        m.start();
    }
}
