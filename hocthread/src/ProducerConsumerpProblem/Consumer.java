package ProducerConsumerProblem;

public class Consumer extends Thread {
    Store store;

    // Constructor nhận vào kho hàng chung
    public Consumer(Store store) {
        this.store = store;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            store.buy(); // Gọi hàm mua sản phẩm
            System.out.println("--Product " + i + " is bought.");
            
            try {
                Thread.sleep(500); // Tạm nghỉ một chút trước khi mua món tiếp theo
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}