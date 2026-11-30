import java.util.Scanner;

enum colors {
	// TO DO
	RED, BLUE, WHITE;
}

class Car {
	int cc, seat, color, door;
	// TO DO

	public Car(String cc, String seat, String color, String door) {
		this.cc = Integer.parseInt(cc);
		this.seat = Integer.parseInt(seat);
		this.color = Integer.parseInt(color);
		this.door = Integer.parseInt(door);
	}
	
	public void show ()throws Exception{
		
		colors color;
		
		if(this.color == 1){
			color = colors.RED;
		} else if (this.color == 2){
			color = colors.BLUE;
		} else if (this.color == 3){
			color = colors.WHITE;
		} else {
			throw new Exception();
		}

		System.out.println(this.cc+"cc"+this.seat+color+this.door);
		
		
	}

}

public class JPD602 {
	public static void main(String args[]) {
		String input = null;
		try {
			Scanner sc = new Scanner(System.in);
			input = sc.nextLine();
			sc.close();

			// TO DO
			String[] a = input.split(" ");
			Car car = new Car(a[0], a[1],a[2],a[3]);
			car.show();


		} catch (Exception ex) {
			System.out.print("error");
			return;
		}
	}
}
