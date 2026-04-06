//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("Weight conversion program");
        System.out.println("1. Convert lbs to kgs ");
        System.out.println("2. Convert kgs to lbs");

        System.out.println("Choose an option : ");
        choice=sc.nextInt();

        if(choice == 1){
            System.out.println("Enter the weight in lbs: ");
            weight =sc.nextDouble();
            newWeight =weight*0.453592;
            System.out.printf("The new weight in kgs is : %.2f", +newWeight);

        }
        if(choice == 2){
            System.out.println("Enter the weight in kgs: ");
            weight =sc.nextDouble();
            newWeight =weight*2.20462;
            System.out.printf("The new weight in lbs is : %.2f", +newWeight);

        }
        else{
            System.out.println("That's not a valid choice");
        }

        sc.close();
    }
}