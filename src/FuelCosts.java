import java.util.Scanner;

public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double tanksize = 0.0; // size of the tank in gallons
        double mpg = 0.0;
        double PricePerGal = 0.0;
        double miles100Cost = 0.0;
        double fullTankDistance = 0.0;
        boolean done = false;
        String trash = "";

        // Input: Tank size
        do {
            System.out.println("Enter the size of the gas tank in gallons: ");
            if (in.hasNextDouble()) {
                tanksize = in.nextDouble();
                in.nextLine();  // clear the newline from the buffer
                if (tanksize <= 0) {
                    System.out.println("Tank size must be greater than zero. Please try again.");
                } else {
                    done = true;
                }
            } else {
                trash = in.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        done = false; // reset for next input

        // Input: MPG
        do {
            System.out.println("Enter the fuel efficiency (miles per gallon): ");
            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                in.nextLine();  // clear the newline from the buffer
                if (mpg <= 0) {
                    System.out.println("MPG must be greater than zero. Please try again.");
                } else {
                    done = true;
                }
            } else {
                trash = in.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        done = false; // reset for next input

        // Input: Price per gallon
        do {
            System.out.println("Enter the price per gallon: ");
            if (in.hasNextDouble()) {
                PricePerGal = in.nextDouble();  // FIXED: assign to correct variable
                in.nextLine();  // clear the newline from the buffer
                if (PricePerGal <= 0) {
                    System.out.println("Price per gallon must be greater than zero. Please try again.");
                } else {
                    done = true;
                }
            } else {
                trash = in.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");
            }
        } while (!done);

        // Calculations
        miles100Cost = (100 / mpg) * PricePerGal;
        fullTankDistance = tanksize * mpg;

        // Output
        System.out.printf("The cost to drive 100 miles is $%.2f\n", miles100Cost);
        System.out.printf("The distance that can be driven on a full tank is %.1f miles\n", fullTankDistance);
    }
}


