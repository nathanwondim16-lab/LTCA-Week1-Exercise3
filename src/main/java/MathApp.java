import java.time.Duration;
import java.util.Random;
public class MathApp {
    public static void main(String[] args) {
        // Step 1

        // Question 1
        double bobSalary = 65000;
        double garySalary = 89000;
        double highestSalary = Math.max(bobSalary, garySalary);

        System.out.printf("1) The highest salary is: %.02f\n", highestSalary);

        // Question 2
        double carPrice = 28500.75;
        double truckPrice = 42150.99;

        System.out.println("2) Cheaper vehicle: " + Math.min(carPrice,truckPrice));


        // Question 3
        double circleRadius = 7.25;
        double area = Math.PI * Math.pow(circleRadius, 2);

        System.out.printf("3) The area of the circle is: %.02f\n", area);


        // Question 4
        double variable = 5.0;
        double squareRoot = Math.sqrt(variable);

        System.out.printf("4) The square root of %.01f is %.02f\n", variable, squareRoot);


        // Question 5
        int x1 = 5;
        int x2 = 85;
        int y1 = 10;
        int y2 = 50;

        double distanceFormula = Math.sqrt(Math.pow(x2 - x1,2) + Math.pow(y2 - y1, 2));

        System.out.println("5) The distance between the points is: " + distanceFormula);


        // Question 6
        double variable2 = -3.8;

        System.out.println("6) The absolute value of " + variable2 + " is: " + Math.abs(variable2));


        // Question 7
        Random random = new Random();
        double randomNumber = random.nextDouble();

        System.out.println("7) Here's a random number between 0 and 1: " + randomNumber);

        // Question 8
        Duration duration = Duration.ofDays(24);
        long minutes = duration.toMinutes();
        long milliseconds = duration.toMillis();

        System.out.println("8) There are " + minutes + " minutes in 24 days");
        System.out.println("    8) Bonus: There are " + milliseconds + " milliseconds in 24 days");


    }
}
