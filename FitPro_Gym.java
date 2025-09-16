import java.util.Locale;
import java.util.Scanner;

public class FitPro_Gym {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner input = new Scanner(System.in);

        System.out.println("Bienvenido a FitPro Gym!");
        System.out.print("Como te llamas? ");
        String name = input.nextLine();

        System.out.print("Cual es tu edad? ");
        int age = input.nextInt();
        if (age < 14) {
            System.out.println("No elegible.");
            input.close();
            return;
        }

        System.out.print("Ingresa tu altura en metros (ej. 1.72): ");
        double height = input.nextDouble();

        System.out.print("Ingresa tu peso en kg (ej. 68.5): ");
        double weight = input.nextDouble();

        System.out.println("Que plan deseas?");
        System.out.println("1 - BASICO ($80.0)");
        System.out.println("2 - PLUS ($120.0)");
        System.out.println("3 - PREMIUM ($180.0)");
        System.out.print("Escribe el numero o el nombre del plan: ");
        String planInput = input.next();

        String plan;
        double basePrice;
        switch (planInput.toUpperCase()) {
            case "1":
            case "BASICO":
                plan = "BASICO";
                basePrice = 80.0;
                break;
            case "2":
            case "PLUS":
                plan = "PLUS";
                basePrice = 120.0;
                break;
            case "3":
            case "PREMIUM":
                plan = "PREMIUM";
                basePrice = 180.0;
                break;
            default:
                System.out.println("Plan invalido. Usa 1, 2, 3 o BASICO, PLUS, PREMIUM.");
                input.close();
                return;
        }

        System.out.print("Es tu primera vez? (si/no): ");
        boolean firstTime = input.nextBoolean();

        double discountPercent = 0.0;
        if (firstTime) discountPercent += 10.0;
        if (age >= 16 && age <= 25) discountPercent += 10.0;
        if (discountPercent > 20.0) discountPercent = 20.0;

        double discountAmount = basePrice * (discountPercent / 100.0);
        double finalPrice = basePrice - discountAmount;

        double bmi = weight / (height * height);
        String bmiCategory;
        if (bmi < 18.5) {
            bmiCategory = "Bajo peso";
        } else if (bmi <= 24.9) {
            bmiCategory = "Normal";
        } else if (bmi <= 29.9) {
            bmiCategory = "Sobrepeso";
        } else {
            bmiCategory = "Obesidad";
        }

        System.out.println();
        if (age < 18) {
            System.out.println("Requiere autorizacion de acudiente.");
        }

        System.out.println("===== Resultado de cotizacion =====");
        System.out.println("Nombre: " + name);
        System.out.println("Plan elegido: " + plan);
        System.out.printf("Precio base: $%.2f%n", basePrice);
        System.out.printf("Descuento aplicado: %.0f%% ( -$%.2f )%n", discountPercent, discountAmount);
        System.out.printf("Precio final: $%.2f%n", finalPrice);
        System.out.printf("BMI: %.1f%n", bmi);
        System.out.println("Categoria BMI: " + bmiCategory);

        input.close();
    }
}
