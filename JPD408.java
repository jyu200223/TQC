import java.util.Scanner;

public class JPD408 {

	public static void main(String[] args) {

		try {
			Scanner sc = new Scanner(System.in);

			// TO DO
			String[] a = sc.next().split(":");
			
			
			
			int h = Integer.parseInt(a[0]);
			int m = Integer.parseInt(a[1]);

			if(m >= 60)throw new Exception();
			System.out.println(h/8+"d:"+h%8+"h:"+m+"m");




		} catch (Exception ex) {
			System.out.print("error");
			return;
		}
	}
}
