package ru.alfabank.homework11;


import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        int water = 0;
        int cup;
        CoffeeMachine coffeeMachine = new CoffeeMachine();
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.println("Enter water level");
            water = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error. Enter number.");
        } finally {
            System.out.println();
        }

        try {
            coffeeMachine.makeCoffee(100);
 //           coffeeMachine.makeCoffee(water);
        } catch (NotEnoughWaterException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Check is complete");
        }

        try {
            System.out.println("Enter cup capacity");
//            cup = scanner.nextInt();
            coffeeMachine.calculateCups(1000, 0);
//            coffeeMachine.calculateCups(water, cup);
        } catch (ArithmeticException e) {
            System.out.println("Error. Capsize cannot be equal to 0.");
        } finally {
            System.out.println();
        }

        try {
            System.out.println("Coffee sort");
            String sort = null;
            coffeeMachine.printCoffeeName(sort);
        } catch (NullPointerException e) {
            System.out.println("Coffee name is missing.");
        }

        scanner.close();
    }
}
