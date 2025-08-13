import java.util.Scanner;

public class BMI_Calculation {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter your name ");
        String name = input.nextLine();

        System.out.println("Enter your weight in \"Kg\": ");
        double weight  = input.nextDouble();

        System.out.println("Enter height in \"meter\": ");
        double height = input.nextDouble();

        input.close();


        double bmi = weight/Math.pow(height,2);

        if (bmi<18.5){
            System.out.println("underweight ");
        } else if (bmi>18.5 && bmi<24.9) {
            System.out.println("Normal weight ");
        } else if (bmi>25.0 && bmi<29.9) {
            System.out.println("Overweight ");
        } else if (bmi>30.0 && bmi<34.9) {
            System.out.println("Obese class I");
        } else if (bmi>35.0 && bmi<39.9) {
            System.out.println("Obese class II");
        } else {
            System.out.println("Obese class III");
        }


        System.out.println("====================");
        System.out.println(":thank you: "+ name);
        System.out.println(":your BMI: "+bmi);
        System.out.println("=====================");



    }
}
