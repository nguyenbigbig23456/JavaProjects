package SynchronizedMethod;

/**
 *
 * @author NGOCCHAU1
 */
public class SynchronizedUsing {
    
    public static void main(String[] args) {
        // Khởi tạo 1 đối tượng tác vụ duy nhất
        SynchronizedMethod m1 = new SynchronizedMethod();
        
        // Tạo 3 luồng (thread) cùng chia sẻ chung tác vụ m1
        Thread t1 = new Thread(m1);
        Thread t2 = new Thread(m1);
        Thread t3 = new Thread(m1);
        
        // Đặt tên cho từng luồng để dễ phân biệt khi in ra màn hình
        t1.setName("Thread 1");
        t2.setName("Thread 2");
        t3.setName("Thread 3");
        
        // Bắt đầu khởi chạy cả 3 luồng
        t1.start();
        t2.start();
        t3.start();
    }
    
}