package BaiTapThread; // <--- Sửa tên package

// Lớp đại diện cho Tài khoản ngân hàng
class BankAccount {
    private double balance = 0; // Số dư ban đầu là 0đ

    // Hàm RÚT TIỀN (Đồng bộ)
    public synchronized void withdraw(double amount) {
        System.out.println(">>> Yêu cầu rút: " + amount + " VNĐ");
        
        // Nếu số dư ít hơn số tiền muốn rút -> Chờ nạp thêm
        while (balance < amount) {
            System.out.println("--- Số dư không đủ (" + balance + " VNĐ). Đang chờ nhận tiền chuyển khoản...");
            try {
                wait(); // Khóa luồng rút, đứng chờ
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        // Khi có người báo (notify) và tiền đã đủ, thực hiện trừ tiền
        balance -= amount;
        System.out.println("<<< Rút thành công " + amount + " VNĐ. Số dư còn lại: " + balance + " VNĐ.");
    }

    // Hàm NẠP TIỀN (Đồng bộ)
    public synchronized void deposit(double amount) {
        System.out.println(">>> Đang nạp vào: " + amount + " VNĐ...");
        balance += amount; // Cộng tiền
        System.out.println("<<< Nạp thành công! Số dư hiện tại: " + balance + " VNĐ.");
        
        notify(); // Đánh thức luồng đang chờ rút tiền dậy để kiểm tra xem tiền đủ chưa
    }
}

// Lớp Main để chạy
public class BankTransfer {
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount();

        // Luồng 1: Người Vợ đi siêu thị và quẹt thẻ rút 500k (nhưng thẻ đang hết tiền)
        Thread threadVo = new Thread(new Runnable() {
            @Override
            public void run() {
                myAccount.withdraw(500000);
            }
        });

        // Luồng 2: Người Chồng ở nhà chuyển khoản nạp vào 1 triệu
        Thread threadChong = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // Cố tình cho chồng chuyển tiền chậm 2 giây để thấy người vợ phải đứng đợi
                    Thread.sleep(2000); 
                } catch (InterruptedException e) {}
                
                myAccount.deposit(1000000);
            }
        });

        // Chạy cả 2 luồng
        threadVo.start();
        threadChong.start();
    }
}