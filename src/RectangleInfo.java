import java.util.Scanner;

public class RectangleInfo
{
    static void main(String [] args)
    {

        Scanner in = new Scanner(System.in);
        String trash = "";
        double length = 0.0;
        double width = 0.0;
        double area = 0.0;
        double perimeter = 0.0;
        double hypotenuse = 0.0;
        boolean done = false;



        do {
            System.out.println("Enter the length ");
            if ( (in.hasNextDouble()))
            {
                length = in.nextDouble();
                in.nextLine();  // clear the newline from the buffer
                if (length <= 0) {
                    System.out.println("Length must be greater than zero. Please try again.");
                } else
                {
                    done = true;
                }
            } else
            {
                trash = in.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");

            }
        }while (!done);
        done = false; // reset for next input

        do {
            System.out.println("Enter the width: ");
            if ( (in.hasNextDouble()))
            {
                width = in.nextDouble();
                in.nextLine();  // clear the newline from the buffer
                if (width <= 0) {
                    System.out.println("Width must be greater than zero. Please try again.");
                } else
                {
                    done = true;
                }
            } else  // Not a number
            {
                trash = in.nextLine();
                System.out.println("Illegal number: " + trash + ". Please enter a valid number.");

            }
        }while (!done);
        done = false;

        area = length * width;  // Area calculation
        perimeter = 2 * (length + width); //Perimeter calculation
        hypotenuse = Math.sqrt(length * length + width * width); // Hypotenuse calculation

        System.out.printf("For a rectangle with length %.2f and width %.2f\n", length, width);
        System.out.printf("Area %2f%n", area);
        System.out.printf("Perimeter %.2fn", perimeter);
        }
    }

