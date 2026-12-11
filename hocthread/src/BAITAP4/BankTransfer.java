package BAITAP4; 

class BankAccount {
    // Theo như hình ảnh, số dư ban đầu là 1 triệu
    private double balance = 1000000.0; 

    // Hàm RÚT TIỀN 
    public synchronized void withdraw(String name, double amount) {
        System.out.println(name + " muốn rút: " + amount);
        
        while (balance < amount) {
            System.out.println("!!! Số dư không đủ (" + balance + "). " + name + " đang chờ...");
            try {
                wait(); 
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        
        balance -= amount;
        System.out.println("-> " + name + " rút thành công: " + amount);
    }

    // Hàm NẠP TIỀN 
    public synchronized void deposit(String name, double amount) {
        System.out.println(name + " đang nạp: " + amount);
        balance += amount; 
        System.out.println("-> Nạp thành công. Số dư hiện tại: " + balance);
        
        notify(); 
    }

    // Hàm lấy số dư cuối cùng
    public double getBalance() {
        return balance;
    }
}

// Lớp Main để chạy
public class BankTransfer {
   public static void main(String[] args) {
        // Dòng code ép hệ thống xuất ra console bằng định dạng UTF-8
        try {
            System.setOut(new java.io.PrintStream(System.out, true, "UTF-8"));
        } catch (java.io.UnsupportedEncodingException e) {}

        BankAccount myAccount = new BankAccount();

        // Luồng A: Rút 2.500.000 (Sẽ bị thiếu tiền và phải chờ)
        Thread threadA = new Thread(new Runnable() {
            @Override
            public void run() {
                myAccount.withdraw("Người dùng A", 2500000.0);
            }
        });

        // Luồng B: Nạp 2.000.000 
        Thread threadB = new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    // Tạm dừng 1 giây để đảm bảo Luồng A chạy trước và bị kẹt
                    Thread.sleep(1000); 
                } catch (InterruptedException e) {}
                
                myAccount.deposit("Người dùng B", 2000000.0);
            }
        });

        // Chạy cả 2 luồng
        threadA.start();
        threadB.start();

        // Sử dụng join() để bắt luồng Main phải chờ Luồng A và Luồng B chạy xong hết 
        // rồi mới được phép chạy lệnh in số dư cuối cùng.
        try {
            threadA.join();
            threadB.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // In số dư tổng kết
        System.out.println("Số dư cuối cùng: " + myAccount.getBalance());
    }
}