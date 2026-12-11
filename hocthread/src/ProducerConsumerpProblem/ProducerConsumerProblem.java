package ProducerConsumerProblem;

/**
 *
 * @author NGUYEN
 */
public class ProducerConsumerProblem {

    public static void main(String[] args) {
        // 1. Tạo một đối tượng kho chứa chung
        Store store = new Store();
        
        // 2. Tạo nhà sản xuất và người tiêu dùng, truyền kho chứa chung vào
        Producer pro = new Producer(store);
        Consumer con = new Consumer(store);
        
        // 3. Bắt đầu khởi chạy cả 2 luồng cùng lúc
        pro.start();
        con.start();
    }
    
}