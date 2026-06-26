import java.util.Arrays;

public class FinTrack {
    public static void main(String[] args) {
        System.out.println("--- KHẢO SÁT BIẾN NGUYÊN THỦY (STACK) ---");
        int originalPrice = 500;
        int backupPrice = originalPrice; // Sao chép giá trị
        backupPrice = 700;
        // Kết quả: originalPrice vẫn là 500. Tại sao?
        System.out.println("Original Price: " + originalPrice); 

        System.out.println("\n--- KHẢO SÁT MẢNG DỮ LIỆU (HEAP) ---");
        int[] todayRates = {10, 20, 30}; 
        int[] backupRates = Arrays.copyOf(todayRates, todayRates.length);

        // Thay đổi giá trị trên mảng backup
        backupRates[0] = 99; 
        
        System.out.println("Today Rate [0] (Mảng gốc): " + todayRates[0]); 
        System.out.println("Backup Rate [0] (Mảng sao chép): " + backupRates[0]);

        System.out.println("\n--- GỌI HÀM MODIFY_ARRAY (PASS-BY-VALUE) ---");
        System.out.println("Trước khi gọi hàm, todayRates[1] = " + todayRates[1]);
        modifyArray(todayRates);
        
        System.out.println("\n--- LỖI HỆ THỐNG SẬP (NULL POINTER) ---");
        int[] historyRates = null; 
        // Hệ thống sẽ crash ngay lập tức ở dòng tiếp theo
        System.out.println("Phần tử đầu tiên: " + historyRates[0]); 
    }
    public static void modifyArray(int[] arr) {
        if (arr != null && arr.length > 1) {
            arr[1] = 888;
            
            arr = new int[]{999, 999, 999};
            arr[1] = 0;
        }
    }
}