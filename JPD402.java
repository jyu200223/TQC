import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class JPD402 {


	public static void main(String[] args) {
		try {
			Scanner sc = new Scanner(System.in);
			// TO DO
			DateTimeFormatter f = DateTimeFormatter.BASIC_ISO_DATE;
			LocalDate a = LocalDate.parse(sc.next(), f);
			LocalDate b = LocalDate.parse(sc.next(), f);
			ChronoUnit.DAYS.between(a, b);
			System.out.println(Math.abs(ChronoUnit.DAYS.between(a, b)));
	
			SimpleDateFormat sdf;			// TO DO



		} catch (Exception ex) {
			System.out.print("error");
			return;
		}
	}

			// TO DO
}
