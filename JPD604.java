import java.util.Scanner;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

abstract class Clerk {
	String name;
	double rate;
	double hours;
	double salary;
	boolean isManager;

	Clerk(String n, double r, double h, boolean i) {
		name = n;
		rate = r;
		hours = h;
		isManager = i;
	}

	abstract double salary();
}

class PartTime extends Clerk {

	PartTime(String n, double r, double h, boolean i) {
		super(n, r, h, i);
	}

	public double salary() {
		return hours * rate;
	}
}

class FullTime extends Clerk {

	FullTime(String n, double r, double h, boolean i) {
		super(n, r, h, i);
	}

	public double salary() {
		// TO DO
		if (isManager) {
			return (8 * rate + (hours - 8) * rate * 0.9) *1.2;
		}
		return 8 * rate + (hours - 8) * rate * 0.9;
	}
}

public class JPD604 {
	public static void main(String argv[]) {

		try {
			String pathname = "read.txt";
			File f = new File(pathname);
			FileReader fr = new FileReader(f);
			BufferedReader br = new BufferedReader(fr);
			String line = "";
			
			

			String[] name = new String[7];
			String[] type = new String[7];
			int[] hour = new int[7];



			// TO DO
			for(int i=0; i<7; i++){
				line = br.readLine();
				String[] a = line.split(",");
				name[i] = a[1];
				type[i] = a[0];
				hour[i] = Integer.parseInt(a[2]);
			}
			Scanner sc = new Scanner(System.in);
			String[] b = sc.nextLine().split(" ");
			
			if (b.length != 2) throw new Exception();


			int P_money = Integer.parseInt(b[0]);
			int F_money = Integer.parseInt(b[1]);
			int total = 0;


			for(int i=0; i<7; i++){
				if (type[i].equals("p")) {
					PartTime pTime = new PartTime(name[i], P_money, hour[i], false);
					total += pTime.salary();
				}else if(type[i].equals("f")){
					FullTime fTime = new FullTime(name[i], F_money, hour[i], false);
					total += fTime.salary();
				}else if(type[i].equals("m")){
					FullTime fTime = new FullTime(name[i], F_money, hour[i], true);
					total += fTime.salary();

				}

			}

			System.out.println("PartTime:"+P_money+",FullTime:"+F_money+",Salary:"+total);
		} catch (Exception e) {
			System.out.print("error");
			return;
		}
	}
}