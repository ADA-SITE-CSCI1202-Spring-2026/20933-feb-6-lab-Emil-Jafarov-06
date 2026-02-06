import java.util.Scanner;

public class Time {

    public static void main() {
        Scanner scanner = new Scanner(System.in);
        int seconds = scanner.nextInt();
        int hours = seconds/3600;
        int minutes = (seconds/60)%60;
        int second = seconds%60;
        System.out.println(hours + " hours, " + minutes + " minutes, and " + second + " seconds.");
    }

}
