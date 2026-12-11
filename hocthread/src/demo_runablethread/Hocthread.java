package demo_runablethread;

/**
 *
 * @author NGUYEN
 */

// 1. Tạo một class định nghĩa công việc cho luồng, bắt buộc implements Runnable
class CongViecCuaLuong implements Runnable {
    @Override
    public void run() {
        // Vòng lặp in ra 5 lần, mỗi lần cách nhau 0.5 giây
        for (int i = 1; i <= 5; i++) {
            System.out.println("-> Luồng con đang chạy: bước " + i);
            try {
                Thread.sleep(500); // Tạm dừng 500 mili-giây (0.5s)
            } catch (InterruptedException e) {
                System.out.println("Luồng con bị ngắt!");
            }
        }
        System.out.println("-> LUỒNG CON ĐÃ HOÀN THÀNH.");
    }
}

public class Hocthread {

    public static void main(String[] args) {
        System.out.println("BẮT ĐẦU LUỒNG CHÍNH (MAIN THREAD).");

        // 2. Khởi tạo đối tượng chứa tác vụ
        CongViecCuaLuong task = new CongViecCuaLuong();
        
        // 3. Đưa tác vụ vào một Thread (Luồng)
        Thread luongCon = new Thread(task);
        
        // 4. Bắt đầu khởi chạy luồng con
        luongCon.start();

        // 5. Trong lúc luồng con đang chạy, luồng chính cũng làm việc song song
        for (int i = 1; i <= 5; i++) {
            System.out.println("Luồng chính đang chạy: bước " + i);
            try {
                Thread.sleep(500); // Tạm dừng 500 mili-giây (0.5s)
            } catch (InterruptedException e) {
                System.out.println("Luồng chính bị ngắt!");
            }
        }
        
        System.out.println("LUỒNG CHÍNH ĐÃ HOÀN THÀNH.");
    }
}