package BAITAP4;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author NGUYEN
 */



public class MyThread1 implements Runnable {

    @Override
    public void run() {
        // In ra 10 số tự nhiên đầu tiên
        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " in ra số: " + i);
            try {
                Thread.sleep(500); // Mỗi lần in cách nhau 500 milliseconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        MyThread1 task = new MyThread1();

        // Tạo 2 object thread
        Thread thread1 = new Thread(task);
        thread1.setName("Thread-1 (MAX)");
        
        Thread thread2 = new Thread(task);
        thread2.setName("Thread-2 (MIN)");

        // Set độ ưu tiên tương ứng
        thread1.setPriority(Thread.MAX_PRIORITY); // Mức 10 (Cao nhất)
        thread2.setPriority(Thread.MIN_PRIORITY); // Mức 1 (Thấp nhất)

        // Bắt đầu chạy
        thread1.start();
        thread2.start();
        
        /* * Lưu ý nhỏ: Việc setPriority chỉ mang tính chất "GỢI Ý" cho hệ điều hành
         * ưu tiên chạy thread1 nhiều hơn. Trong thực tế, hệ điều hành vẫn có thể cho
         * thread2 chạy xen kẽ, nhưng tần suất thread1 được chia CPU sẽ cao hơn.
         */
    }
}