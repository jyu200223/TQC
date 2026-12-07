import java.io.File;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Scanner;

public class JPD504 {

	public static void main(String[] args) {
		String[] new_student = { "Sam", "1981/10/1", "A234567890" };

		try {
			Scanner sc = new Scanner(System.in);
			String input = sc.nextLine();
			sc.close();

			if (!input.matches("[0-9]+ [0-9]+ [0-9]+")) {
				throw new Exception();
			}

			String[] scores = input.split(" ");
			for (int i = 0; i < 3; i++) {
				int score = Integer.parseInt(scores[i]);
				if (score < 0 || score > 100) {
					throw new Exception();
				}
			}

			String output = String.join(",", new_student) + "," + String.join(",", scores);
			try (BufferedWriter writer = new BufferedWriter(new FileWriter(new File("write.txt"), true))) {
				writer.write(output);
				writer.newLine();
			}
			System.out.print(output);
		} catch (Exception ex) {
			System.out.print("error");
		}
	}
}