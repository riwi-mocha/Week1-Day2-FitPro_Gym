import java.util.Scanner;

public class FitPro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Leer nombre
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        // Leer edad
        System.out.print("Enter your age: ");
        int age = input.nextInt();

        // Leer altura (en metros)
        double height = 0.0;
        boolean validHeight = false;
        while (!validHeight) {
            System.out.print("Enter your height (in meters): ");
            try {
                height = input.nextDouble();
                validHeight = true; // Si no hay error, es un valor valido
            } catch (Exception e) {
                System.out.println("Invalid input for height. Please enter a valid number (e.g., 1.80).");
                input.nextLine(); // Limpiar el buffer
            }
        }

        // Leer peso
        double weight = 0.0;
        boolean validWeight = false;
        while (!validWeight) {
            System.out.print("Enter your weight: ");
            try {
                weight = input.nextDouble();
                validWeight = true; // Si no hay error, es un valor valido
            } catch (Exception e) {
                System.out.println("Invalid input for weight. Please enter a valid number.");
                input.nextLine(); // Limpiar el buffer
            }
        }

        // Leer plan
        input.nextLine(); // Limpiar buffer antes de leer plan
        System.out.print("Plan (BASIC, PLUS, PREMIUM): ");
        String plan = input.nextLine().trim().toUpperCase();

        boolean primeraVez = true;

        double precioBase = 0.0;
        if (plan.equals("BASIC")) {
            precioBase = 80.0;
        } else if (plan.equals("PLUS")) {
            precioBase = 120.0;
        } else if (plan.equals("PREMIUM")) {
            precioBase = 180.0;
        } else {
            System.out.println("Invalid plan, please choose a correct option");
            input.close();
            return;
        }

        if (age < 14) {
            System.out.println("Not eligible (you are under 14 years old)");
            input.close();
            return;
        }

        boolean requiresAuthorization = age < 18;

        double discountPercent = 0.0;
        if (primeraVez) {
            discountPercent += 10.0;
        }
        if (age >= 16 && age <= 25) {
            discountPercent += 10.0;
        }
        if (discountPercent > 20.0) {
            discountPercent = 20.0;
        }

        double discountAmount = precioBase * (discountPercent / 100.0);
        double finalPrice = precioBase - discountAmount;

        // Calcular IMC
        double bmi = weight / (height * height);
        String bmiCategory;

        if (bmi < 18.5) {
            bmiCategory = "UnderWeight";
        } else if (bmi < 25) {
            bmiCategory = "NormalWeight";
        } else if (bmi < 30) {
            bmiCategory = "OverWeight";
        } else {
            bmiCategory = "Obesity";
        }

        // Mostrar la informacion
        System.out.println("\n--- User Info ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Height: " + height);
        System.out.println("Weight: " + weight);
        System.out.println("Plan: " + plan);
        System.out.println("Base Price: $ " + precioBase);
        System.out.println("Discount: " + discountPercent + "%");
        System.out.println("Final Price: $" + finalPrice);
        System.out.println("BMI: " + bmi + " -> " + bmiCategory);
        if (requiresAuthorization) {
            System.out.println("Requires parental authorization");
        }

        input.close();
    }
}