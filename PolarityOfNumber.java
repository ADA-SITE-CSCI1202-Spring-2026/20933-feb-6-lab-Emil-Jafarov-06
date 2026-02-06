import java.util.Scanner;

public class PolarityOfNumber {

    public static void main() {

        Scanner scanner = new Scanner(System.in);
        double d = scanner.nextDouble();

        if(d==0){
            System.out.println("neutral");
        } else if(d > 0){
            System.out.printf("positive");
        } else{
            System.out.println("negative");
        }

    }

}
