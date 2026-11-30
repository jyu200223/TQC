import java.util.Scanner;

public class JPD306 {

	public static void main(String args[]) {

		int a[][] = { { 1, 2, 3 }, { 4, 5, 6 } };
		int b[][] = new int[2][3];
		int c[][] = new int[2][3];

		Scanner sc = new Scanner(System.in);
		// TO DO
		String[] s = sc.nextLine().split(" ");
		try {
			// TO DO

			int count = 0;
			if (s.length != 6) {
				throw new Exception();
			}

			
				for (int j=0; j<2; j++){
					for (int k=0; k<3; k++){
						
							b[j][k] = Integer.parseInt(s[count++]);
							
						
					}
				
		}
		compute(a, b, c);
		print(c);								
		} catch (Exception e) {
			System.out.print("error");
			return;
		}


		
	}

	public static void compute(int[][] a, int[][] b, int[][] c) {
		// TO DO
		for (int j = 0; j < 2; j++) {
			for (int k = 0; k < 3; k++) {
				c[j][k] = a[j][k] + b[j][k];
			}
		}
	}

	public static void print(int[][] s) {
		// TO DO
			//System.out.printf("%4d", );
			for (int j = 0; j < 2; j++) {
				for (int k = 0; k < 3; k++) {
				System.out.printf("%4d", s[j][k]);
			}
			System.out.println();
		}
	}
}