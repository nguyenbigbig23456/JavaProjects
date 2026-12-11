/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package NoneRaceProblem;

/**
 *
 * @author NGUYEN
 */
public class AddThread extends Thread {
    NoneRaceProblem parent; // Biến lưu trữ đối tượng của class chính

    // Hàm tạo nhận vào class chính
    public AddThread(NoneRaceProblem parent) {
        this.parent = parent;
    }

    @Override
    public void run() {
        while (true) {
            try {
                // Truy cập biến 'num1', 'num2' và hàm 'randomNumbers()' thông qua parent
                System.out.println(parent.num1 + parent.num2);
                parent.randomNumbers();
                Thread.sleep(500);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
