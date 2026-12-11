package ProducerConsumerProblem; // Lưu ý sửa dòng này nếu NetBeans gợi ý đổi tên

public class Store {
    boolean hasProduct = false;
    long product = 0; // Biến lưu trữ mã sản phẩm

    // Hàm dành cho Producer đưa sản phẩm vào kho
    public synchronized void put(long x) {
        while (hasProduct) { // Nếu kho ĐÃ CÓ hàng thì đợi
            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        product = x;      // Đưa sản phẩm x vào kho
        hasProduct = true; // Đánh dấu là đã có hàng
        notify();         // Đánh thức Consumer dậy mua hàng
    }

    // Hàm dành cho Consumer lấy sản phẩm từ kho
    public synchronized long get() {
        while (!hasProduct) { // Nếu kho KHÔNG CÓ hàng thì đợi
            try {
                // System.out.println("Consumer is waiting for new product."); // (Đã có bên Consumer)
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        long x = product;   // Lấy sản phẩm ra
        hasProduct = false; // Đánh dấu kho trống
        notify();           // Đánh thức Producer dậy sản xuất tiếp
        
        return x; // Trả về mã sản phẩm cho Consumer
    }
}