import java.util.Scanner;

public class JPD304 {

	public static void main(String[] args) {

		int[] scores = { 100, 100, 95, 95, 92, 91, 90, 100, 88, 88, 87, 87, 90, 91, 85, 80, 81, 82, 82, 89 };
		Scanner sc = new Scanner(System.in);
		// TO DO
		int sum = 0;
		
		int count = 0;

		try {
			// TO DO
			int a = sc.nextInt();
			for (int i : scores) {
				if (i != a) {
					sum += i;
					count++;
				}
			}


		} catch (Exception e) {

			// TO DO
		}

		// TO DO
		System.out.printf("%.2f", (double) sum / count);
	}
}