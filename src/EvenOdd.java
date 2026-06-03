class EvenThread extends Thread{
    @Override
    public void run() {
        for(int i=0; i<10; i++){
            if(i%2 == 0) System.out.println("even "+i);
        }
    }
}

class OddThread extends Thread{
    @Override
    public void run() {
        for(int i=0; i<10; i++){
            if(i%2 != 0) System.out.println("odd "+i);
        }
    }
}

public class EvenOdd {
    public static void main(String[] args) {
        new EvenThread().start();
        new OddThread().start();
    }
}
