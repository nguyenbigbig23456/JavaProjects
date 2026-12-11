/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PhuongThucThread;

/**
 *
 * @author NGUYEN
 */
public class ThreadProperties extends Thread {

    // Constructor nhận tên luồng và tự động khởi chạy
    public ThreadProperties(String name) {
        super(name);
        this.start();
    }

    // Hàm in ra các thuộc tính của một luồng
    public static void showProperties(Thread t) {
        System.out.println("I'm the " + t.getName() + " thread");
        System.out.println("--My ID:" + t.getId());
        System.out.println("--My Name:" + t.getName());
        System.out.println("--My priority:" + t.getPriority());
        System.out.println("--My state:" + t.getState());
        System.out.println("--I'm a deamon:" + t.isDaemon());
        System.out.println("--I'm a alive:" + t.isAlive());
    }

    @Override
    public void run() {
        // Khi luồng con chạy, nó sẽ gọi hàm showProperties để in thông tin của chính nó
        showProperties(this);
    }

    public static void main(String[] args) {
        // In ra số lượng luồng đang hoạt động
        System.out.println("Thread count:" + Thread.activeCount());
        
        // Lấy luồng chính (Main thread) và in thuộc tính
        Thread t = Thread.currentThread();
        showProperties(t);
        
        // Khởi tạo 2 luồng con mới có tên là Son1 và Son2
        ThreadProperties t1 = new ThreadProperties("Son1");
        ThreadProperties t2 = new ThreadProperties("Son2");
        
        // In lại số lượng luồng đang hoạt động sau khi tạo thêm 2 luồng con
        System.out.println("Thread count:" + Thread.activeCount());
    }
}
