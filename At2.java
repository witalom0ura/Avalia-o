import java.util.Scanner;

public class At2 {
    public static void main(String[] args) {
 (Scanner scanner = new Scanner(System.in)) {
            float c = scanner.nextFloat();
            float f = ((c * 9 / 5) + 32);
            double k = c + 273.15;
            System.out.println(c + "°C, " + f + "°F, " + k + "°K ");
        }
    }
}
