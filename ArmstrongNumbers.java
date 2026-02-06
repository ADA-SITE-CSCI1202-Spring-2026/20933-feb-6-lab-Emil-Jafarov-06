import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ArmstrongNumbers {

    public static void main() {
        System.out.println("How many numbers will you enter?\n" +
                "1 : Check the number you entered for armstrong case.\n" +
                "2 : Check the numbers in the interval you entered for armstrong case.");

        Scanner scanner = new Scanner(System.in);
        int num = Integer.parseInt(scanner.nextLine());
        if(num==1){
            int number = Integer.parseInt(scanner.nextLine());
            if(checkArmstrong(number)) System.out.println("Armstrong number");
            else System.out.println("Not armstrong number");
        } else if(num==2){
            int firstNumber = Integer.parseInt(scanner.nextLine());
            int secondNumber = Integer.parseInt(scanner.nextLine());
            List<Integer> list = new ArrayList<Integer>();
            for(int i=firstNumber; i<=secondNumber; i++){
                if(checkArmstrong(i)) list.add(i);
            }
            System.out.println(list);
        } else {
            System.out.println("Invalid number!");
        }

    }

    public static boolean checkArmstrong(int num){
        int sum = 0, n = num;
        while(n>0){
            int rem = n%10;
            n = n/10;
            sum += rem*rem*rem;
        }
        return sum == num;
    }


}
