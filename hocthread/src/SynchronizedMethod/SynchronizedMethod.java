package SynchronizedMethod;

/**
 *
 * @author NGOCCHAU1
 */
public class SynchronizedMethod implements Runnable {

    // Từ khóa 'synchronized' giúp khóa phương thức này lại.
    // Nếu có nhiều luồng cùng gọi hàm run() của một đối tượng, 
    // luồng nào vào trước sẽ khóa cửa lại làm hết việc rồi mới đến lượt luồng kia.
    @Override
    public synchronized void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(Thread.currentThread().getName() + ":" + i);
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) { // Đã sửa để hết báo gạch vàng
                System.out.println();
            }
        }
        System.out.println("Finished " + Thread.currentThread().getName());
    }
}