package ru.alfabank.homework11;

public class CoffeeMachine {

    public void makeCoffee(int waterLevel) {
        if (waterLevel < 200) {
            throw new NotEnoughWaterException("Please, add more water!");
        } else {System.out.println("Enjoy Your Coffee!");}
    }

   public void calculateCups(int waterLevel, int cupsCapacity) {
        int numberOfCups = waterLevel / cupsCapacity;
       System.out.println("You can get " + numberOfCups + " cups of coffee");
   }

   public void printCoffeeName(String coffeeName) {
       System.out.println(coffeeName.toUpperCase());
   }
}
