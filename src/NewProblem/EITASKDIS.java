package NewProblem;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class EITASKDIS {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] jobs = new int[m];
        for (int i = 0; i < m; i++) {
            jobs[i] = sc.nextInt();
        }

        // Bước 1: Sắp xếp các công việc theo thời gian hoàn thành (tăng dần)
        Arrays.sort(jobs);

        // Khởi tạo ArrayList lưu thời gian làm việc của n người (ban đầu ai cũng làm 0 thời gian)
        // Bắt buộc dùng Long để chống tràn số vì tổng thời gian có thể rất lớn
        ArrayList<Long> workers = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            workers.add(0L);
        }

        // Bước 2 & 3: Phân công công việc lớn nhất trước
        // Duyệt mảng công việc từ cuối về đầu
        for (int i = m - 1; i >= 0; i--) {
            // Tìm người làm ít thời gian nhất trong ArrayList
            int minIndex = 0;
            long minTime = workers.get(0);
            
            for (int j = 1; j < n; j++) {
                if (workers.get(j) < minTime) {
                    minTime = workers.get(j);
                    minIndex = j;
                }
            }
            
            // Giao công việc hiện tại cho người tìm được
            long newTime = workers.get(minIndex) + jobs[i];
            workers.set(minIndex, newTime);
        }

        // Dùng StringBuilder để gom kết quả và in ra trên 1 dòng
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(workers.get(i)).append(" ");
        }
        
        System.out.println(sb.toString().trim());
    }
}