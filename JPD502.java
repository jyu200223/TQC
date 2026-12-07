
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Scanner;

public class JPD502 {

    static Path p = Paths.get("write.txt");

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        sc.close();

        // 檢查是否為空值
        if (input.isEmpty()) {
            System.out.print("error");
            return;
        }

        try {
            // 寫入檔案（預設覆蓋舊資料）
            BufferedWriter bw = Files.newBufferedWriter(p);
            bw.write(input);
            bw.close();

            // 從檔案讀取內容
            BufferedReader br = new BufferedReader(
                new FileReader("write.txt")
            );

            String line = br.readLine();
            br.close();

            // 輸出檔案內容
            print(line);

        } catch (Exception e) {
            System.out.print("error");
            return;
        }
    }

    public static void print(String line) {
        System.out.print("write:" + line);
    }
}
