import java.util.Scanner;
public class RentalCarApplication {
    public static void main(String[]arg){
        //prompt the user for know values.
        Scanner scanner = new Scanner(System.in);
        System.out.print("What day will you pick up the car?: ");
        String pickUp = scanner.nextLine();

        System.out.print("How many days will you be renting?: ");
        double days = scanner.nextDouble();


        System.out.print("How old are you?: ");
        double age = scanner.nextDouble();

        //compute unknown values.
        double basicRate = 29.99;
        double percentage = .30;
        double surcharge = 0;
        double underAge = 0;

        if (age <= 25){
            underAge = (percentage * basicRate) + basicRate;
        }
        scanner.nextLine();

        System.out.print("Do you want a toll tag?: ");
        String tollTag = scanner.nextLine();
        if (tollTag.equalsIgnoreCase("yes")){
            surcharge += days * 3.95;
        }
        System.out.print("Do you want a GPS?: ");
        String gps = scanner.nextLine();
        if (gps.equalsIgnoreCase("yes")){
            surcharge += days * 2.95;
        }
        System.out.print("Do you want a roadside assistance?: ");
        String roadSide = scanner.nextLine();
        if (roadSide.equalsIgnoreCase("yes")){
            surcharge += days * 3.95;
        }
        double basicPrice = days * basicRate;
        double optionsCost = surcharge;
        double underageDriver = underAge;
        double totalCost = basicPrice + optionsCost + underageDriver;

        //display the output.
        System.out.println("The basic price is: "+ basicPrice);
        System.out.println("The options price is: "+ optionsCost);
        System.out.println("The under aged driver price is: "+ underageDriver);
        System.out.println("The total cost is: "+ totalCost);
    }
}
