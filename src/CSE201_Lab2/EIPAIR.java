package CSE201_Lab2;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class EIPAIR {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int testcase = sc.nextInt();
        for (int t= 0; t<testcase;t++){
            int n = sc.nextInt();
            Map<Long, Long> map = new HashMap<>();
            for (int i = 0; i < n; i++) {
                long num = sc.nextLong();
                
                map.put(num, map.getOrDefault(num, 0L)+1); // cách 2: chỉ có thể push
                
            }
            long ways =0;
                
                List<Long> values = new ArrayList<>(map.values());
                // Cách 1: duyệt qua map để tính số cặp
                for (Long value : values) {
                    ways += (value *(value-1))/2; //cách 2: lấy value để tính số cặp    
                }
                sb.append(ways).append("\n");
            }
        
         System.out.println(sb);
    }
}
