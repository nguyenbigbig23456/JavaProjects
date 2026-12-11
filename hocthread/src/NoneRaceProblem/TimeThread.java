/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NoneRaceProblem;

/**
 *
 * @author NGUYEN
 */
import java.util.Date;

public class TimeThread extends Thread {
    NoneRaceProblem parent; // Biến lưu trữ đối tượng của class chính

    // Hàm tạo nhận vào class chính
    public TimeThread(NoneRaceProblem parent) {
        this.parent = parent;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // Truy cập biến 'd' thông qua đối tượng parent
                System.out.println(parent.d);
                Thread.sleep(1000);
                parent.d = new Date(System.currentTimeMillis());
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
