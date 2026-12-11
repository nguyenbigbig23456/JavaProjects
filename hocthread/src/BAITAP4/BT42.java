package BaiTapThread; // <--- Sửa tên package

public class MyThread2 {

    public static void main(String[] args) {
        // Tạo Thread 1 in số chẵn
        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 2; i <= 10; i += 2) {
                    System.out.println("Thread 1 (Số chẵn): " + i);
                    try { Thread.sleep(200); } catch (InterruptedException e) {}
                }
            }
        });

        // Tạo Thread 2 in số lẻ
        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                for (int i = 1; i <= 10; i += 2) {
                    System.out.println("Thread 2 (Số lẻ): " + i);
                    try { Thread.sleep(200); } catch (InterruptedException e) {}
                }
            }
        });

        try {
            thread1.start(); // Cho thread1 chạy trước
            
            // Hàm join() bắt buộc luồng chính (Main) phải đợi thread1 
            // CHẠY XONG HOÀN TOÀN thì mới được đi tiếp xuống dòng dưới.
            thread1.join();  
            
            thread2.start(); // thread1 xong rồi thì thread2 mới được start
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}