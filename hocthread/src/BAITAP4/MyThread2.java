package BAITAP4;

public class MyThread2 {

    public static void main(String[] args) {
 
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 2; i <= 10; i += 2) {
                    System.out.println("Thread 1 (So chan): " + i);
                    try { Thread.sleep(200); } catch (InterruptedException e) {}
                }
            }
        });

        // Tạo Thread 2 in số lẻ
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 10; i += 2) {
                    System.out.println("Thread 2 (So le): " + i);
                    try { Thread.sleep(200); } catch (InterruptedException e) {}
                }
            }
        });

        try {
            thread1.start(); 
            
            thread1.join();  
            
            thread2.start(); 
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}