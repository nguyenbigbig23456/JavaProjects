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

public class NoneRaceProblem {
    // Để public hoặc mặc định để các class khác cùng package có thể truy cập
    public Date d = null;
    public long num1 = 0, num2 = 0;

    public NoneRaceProblem() {
        d = new Date(System.currentTimeMillis());
        randomNumbers();
        
        // Truyền chính đối tượng này (this) vào luồng để luồng có thể đọc/ghi dữ liệu
        TimeThread t1 = new TimeThread(this);
        AddThread t2 = new AddThread(this);
        
        t1.start();
        t2.start();
    }

    public void randomNumbers() {
        num1 = Math.round(Math.random() * 10000000);
        num2 = Math.round(Math.random() * 10000000);
    }

    public static void main(String[] args) {
        new NoneRaceProblem();
    }
}
S