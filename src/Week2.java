import java.util.Scanner;

public class Week2 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        /* =========================
           LEVEL 1 PRACTICE PROGRAMS
           ========================= */

        // Program 1: Check if number is divisible by 5
        System.out.println("LEVEL 1 - Program 1 : Divisible by 5");
        int number = input.nextInt();

        if (number % 5 == 0) {
            System.out.println("The number " + number + " is divisible by 5");
        } else {
            System.out.println("The number " + number + " is not divisible by 5");
        }

        // Program 2: Check if first number is smallest
        System.out.println("\nLEVEL 1 - Program 2 : First number smallest");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        boolean smallest = num1 < num2 && num1 < num3;
        System.out.println("Is the first number the smallest? " + smallest);

        // Program 3: Check which number is largest
        System.out.println("\nLEVEL 1 - Program 3 : Largest number");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        System.out.println("Is first number largest? " + (a > b && a > c));
        System.out.println("Is second number largest? " + (b > a && b > c));
        System.out.println("Is third number largest? " + (c > a && c > b));

        // Program 4: Voting eligibility
        System.out.println("\nLEVEL 1 - Program 4 : Voting Eligibility");
        int age = input.nextInt();

        if (age >= 18) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        /* =========================
           LEVEL 2 PRACTICE PROGRAMS
           ========================= */

        // Program 1: Odd and Even numbers
        System.out.println("\nLEVEL 2 - Program 1 : Odd and Even numbers");
        int limit = input.nextInt();

        for (int i = 1; i <= limit; i++) {
            if (i % 2 == 0) {
                System.out.println(i + " is Even");
            } else {
                System.out.println(i + " is Odd");
            }
        }

        // Program 2: Multiplication table from 6 to 9
        System.out.println("\nLEVEL 2 - Program 2 : Multiplication Table");
        int tableNumber = input.nextInt();

        for (int i = 6; i <= 9; i++) {
            System.out.println(tableNumber + " * " + i + " = " + (tableNumber * i));
        }

        // Program 3: Power of a number
        System.out.println("\nLEVEL 2 - Program 3 : Power of number");
        int base = input.nextInt();
        int power = input.nextInt();

        int result = 1;

        for (int i = 1; i <= power; i++) {
            result = result * base;
        }

        System.out.println("Result = " + result);

        /* =========================
           LEVEL 3 PRACTICE PROGRAMS
           ========================= */

        // Program 1: Leap Year
        System.out.println("\nLEVEL 3 - Program 1 : Leap Year");
        int year = input.nextInt();

        if (year >= 1582) {
            if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                System.out.println(year + " is a Leap Year");
            } else {
                System.out.println(year + " is not a Leap Year");
            }
        } else {
            System.out.println("Year should be >= 1582");
        }

        // Program 2: Prime Number
        System.out.println("\nLEVEL 3 - Program 2 : Prime Number");
        int primeNumber = input.nextInt();

        boolean isPrime = true;

        if (primeNumber <= 1) {
            isPrime = false;
        } else {
            for (int i = 2; i < primeNumber; i++) {
                if (primeNumber % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        if (isPrime) {
            System.out.println(primeNumber + " is a Prime Number");
        } else {
            System.out.println(primeNumber + " is not a Prime Number");
        }

        input.close();
    }
}