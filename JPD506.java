import java.io.File;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;

public class JPD506 {

	public static void main(String[] args) {
		Path ip = Paths.get("read.txt");
		Path op = Paths.get("write.txt");
		try (BufferedReader br = Files.newBufferedReader(ip);
			 BufferedWriter bw = Files.newBufferedWriter(op)) {
			
			List<String> a = br.readAllLines();
			
			
			Scanner sc = new Scanner(System.in);
			int judge = sc.nextInt();
			
			if (judge < 1 || judge > 13) {
				throw new Exception();
			}
			
			
			sc.close();
			// TO DO
			

			
			
			for (String s : a) {
				String[] c = s.split(",");
				if (Integer.parseInt(c[0]) == judge) {
					System.out.println("Delete:" + c[0] + " " + c[1]);	
				}else {
					bw.write(s);
					bw.newLine();
				}
				
			}


		} catch (Exception e) {
			System.out.print("error");
			return;
		}
	}

    //System.out.print("Delete:" +          + " " + delete);
}
