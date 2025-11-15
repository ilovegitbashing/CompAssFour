import java.util.Scanner;

public class TempConvUpdated {

    private static final double KELVIN_OFFSET = 273.15;

    public static double convertCelsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    public static double convertFahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    public static double convertCelsiusToKelvin(double celsius) {
        return celsius + KELVIN_OFFSET;
    }

    public static void printMenu() {
        System.out.println("1. Convert Celsius to Fahrenheit");
        System.out.println("2. Convert Fahrenheit to Celsius");
        System.out.println("3. Convert Celsius to Kelvin");
        System.out.println("4. Exit");
    }

    public static int getValidMenuChoice(Scanner scanner) {
        System.out.print("Enter your choice (1-4): ");

        if (!scanner.hasNextInt()) {
            scanner.next(); // discard invalid input
            return -1;
        }
        return scanner.nextInt();
    }

    public static Double getValidTemperature(Scanner scanner, String prompt) {
        System.out.print(prompt + ": ");

        if (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.println("Invalid temperature. Please enter a valid number.");
            return null;
        }
        return scanner.nextDouble();
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Temperature Conversion App!");

        while (true) {

            printMenu();
            int choice = getValidMenuChoice(scanner);

            switch (choice) {
                case 1: {
                    Double celsius = getValidTemperature(scanner, "Enter Celsius");
                    if (celsius != null) {
                        System.out.println("Result: " + convertCelsiusToFahrenheit(celsius));
                    }
                    break;
                }
                case 2: {
                    Double fahrenheit = getValidTemperature(scanner, "Enter Fahrenheit");
                    if (fahrenheit != null) {
                        System.out.println("Result: " + convertFahrenheitToCelsius(fahrenheit));
                    }
                    break;
                }
                case 3: {
                    Double celsius = getValidTemperature(scanner, "Enter Celsius");
                    if (celsius != null) {
                        System.out.println("Result: " + convertCelsiusToKelvin(celsius));
                    }
                    break;
                }
                case 4:
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please enter a number between 1 and 4.");
            }
        }
    }
}
