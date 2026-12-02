import java.io.IOException;
import java.util.Scanner;

public class BMICalculator {
    public static double formula(double height, double weight){
        return weight / ( height * height);
    }

    public static void main(String[] args) throws IOException {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Weight:");
        double weight = scanner.nextDouble();

        System.out.print("Height:");
        double height = scanner.nextDouble();

        double bmi = formula(height, weight);
        System.out.printf("BMI: %2f", bmi);

        scanner.close();
    }

}

