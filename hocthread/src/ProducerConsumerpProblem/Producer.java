package ProducerConsumerProblem;

public class Producer extends Thread {
    Store store = null;

    // Constructor nhận vào kho hàng
    public Producer(Store s) {
        store = s;
    }

    @Override
    public void run() {
        long i = 1; // Mã sản phẩm bắt đầu từ 1
        while (true) {
            try {
                store.put(i); // Đưa sản phẩm thứ i vào kho
                System.out.println("**Product " + i + " is made");
                i++; // Tăng mã sản phẩm lên cho lần sau
                
                // Tạm nghỉ một chút trước khi làm món tiếp theo
                Thread.sleep(400); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}