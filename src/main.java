
import java.util.Scanner;

public class main {
    public static String firstTime = "";
    public static double WEIGHT = 0;
    public static double HEIGH = 0;
    public static String bmiCategory = "";
    public static String membershipType = "";
    public static double price = 0;
    public static double discount = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to FitPro Gym!");

            // User's name input and validation
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();

            while (name.isBlank()) {
                System.out.println("The name cannot be empty. Please enter your name.");
                System.out.print("Enter your name: ");
                name = scanner.nextLine();
            }

            // User's age input and validation
            int age;
            do {
                System.out.println(name + ", how old are you?");
                age = scanner.nextInt();
                if (age < 0) {
                    System.out.println("Age cannot be negative. Please enter a valid age.");
                } else if (age < 14) {
                    System.out.println("Sorry, you must be at least 14 years old to join the gym.");
                } else if (age < 18) {
                    System.out.println("You need parental consent to join the gym.");
                } else {
                    System.out.println("You are eligible for membership!");
                }
            } while (age < 0);

            if (age >= 14) {
                // First time being a member
                System.out.print("Is this your first time being a member? (yes/no): ");
                String firstTime = scanner.next().toLowerCase();
                
                while (!firstTime.equals("yes") && !firstTime.equals("no")) {
                    System.out.println("Invalid input. Please answer 'yes' or 'no'.");
                    System.out.print("Is this your first time being a member? (yes/no): ");
                    firstTime = scanner.next().toLowerCase();
                }

                // BMI calculation for users 14 and older
                System.out.print("Great! so now let's calculate your BMI. Please enter your WEIGHT in kg: ");
                double WEIGHT = scanner.nextDouble();

                while (WEIGHT <= 0) {
                    System.out.println("WEIGHT must be a positive number. Please enter your WEIGHT in kg: ");
                    WEIGHT = scanner.nextDouble();
                }

                System.out.print("Now, please enter your HEIGH in meters: ");
                double HEIGH = scanner.nextDouble();

                while (HEIGH <= 0) {
                    System.out.println("HEIGH must be a positive number. Please enter your HEIGH in meters: ");
                    HEIGH = scanner.nextDouble();
                }

                double bmi = WEIGHT / (HEIGH * HEIGH);

                // Display BMI category
                if (bmi < 18.5) {
                    bmiCategory = "underweight";
                } else if (bmi < 24.9) {
                    bmiCategory = "normal weight";
                } else if (bmi < 29.9) {
                    bmiCategory = "overweight";
                } else {
                    bmiCategory = "obese";
                }

                // Selecting membership type Basic:80 , Premium:120 , VIP:180
                int validMembership = 0;
                do {
                System.out.println("We offer three types of memberships:");
                System.out.println("1. Basic: ");
                System.out.println("2. Premium: ");
                System.out.println("3. VIP: ");
                System.out.print("Please select your membership type (1, 2, or 3): ");
                membershipType = scanner.nextLine();

                switch (membershipType) {
                    case "1" -> {
                        System.out.println("You have selected the Basic membership.");
                        validMembership = 3;
                        membershipType = "Basic";
                        price = 80;
                    }
                    case "2" -> {
                        System.out.println("You have selected the Plus membership.");
                        validMembership = 3;
                        membershipType = "Plus";
                        price = 120;
                    }
                    case "3" -> {
                        System.out.println("You have selected the Premium membership.");
                        validMembership = 3;
                        membershipType = "Premium";
                        price = 180;
                    }
                    default -> {
                        System.out.println("Invalid selection. Please try again.");
                        validMembership++;
                    }
                    
                }
            } while (validMembership < 3);
            }

            if (!"".equals(membershipType)) {
                // Applying discount based on age
                boolean age_based_discount = (age >= 16 && age <= 25);

                if (firstTime.equals("yes")) {
                    discount += 10; // 10% discount for first-time members
                }
                if (age_based_discount) {
                    discount += 10; // 10% discount for young adults
                }
                System.out.printf("Thank you, %s! You have successfully signed up for the %s membership. The base price is %f, and you have a discount of %f%%, so your final price is %f. Finally, your BMI category is %s.%n", name, membershipType, price, discount, price - (price * discount / 100), bmiCategory);

            }
        scanner.close();
        }

    }

