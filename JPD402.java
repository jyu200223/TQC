
import java.util.LinkedHashSet;
import java.util.Random;
import java.util.Scanner;

public class JPD402{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // 輸入亂數種子
            int s = sc.nextInt();

            // 檢查是否介於 1~100
            if (s < 1 || s > 100) {
                throw new Exception();
            }

            // 建立亂數產生器
            Random random = new Random(s);

            // 使用 LinkedHashSet 避免重複
            LinkedHashSet<Integer> a = new LinkedHashSet<>();

            // 產生10個不重複的亂數
            while (a.size() < 10) {
                a.add(random.nextInt(100) + 1);
            }

            // 輸出亂數，數字之間以空格隔開
            for (int i : a) {
                System.out.print(i + " ");
            }

        } catch (Exception ex) {
            System.out.print("error");
            return;
        }

        sc.close();
    }
}
