import java.util.Scanner;

public class JPD310 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		// TO DO

		try {
			// TO DO
			int a = sc.nextInt();
			if (a==0) throw new Exception();
			System.out.println(compute(Math.abs(a)));




		} catch (Exception e) {
			System.out.print("error");
			return;
		}
		// TO DO

	}

	public static int compute(int i) {
		// TO DO
		if (i == 1) return 2;
		return  compute(i - 1) + 3 * i;
	
}
}