import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Name
        String name = "";

        System.out.print("Ingrese su nombre completo: ");
        name = scanner.nextLine();

        while (name.isBlank()) {
            System.out.println("Error, no ingresaste nada");
            System.out.print("Ingrese su nombre completo: ");
            name = scanner.nextLine();
        }

        // Age
        int age = 0;
        boolean passAge = false;

        while (!passAge) {
            try {
                System.out.print("Ingrese su edad: ");
                age = scanner.nextInt();
                scanner.nextLine();
                if (age >= 0) {
                    if(age < 14){
                        System.out.println("No elegible");
                        return;
                    } else {
                        passAge = true;
                    }
                } else {
                    System.out.println("Error, la edad tiene que ser positiva.");
                }

            } catch (Exception e) {
                System.out.println("Error al obtener el numero");
                scanner.nextLine();
            }
        }

        // Height
        double height = 0;

        boolean passHeight = false;

        while (!passHeight) {
            try {
                System.out.print("Ingrese su estatura en metros: ");
                height = scanner.nextDouble();
                scanner.nextLine();
                if (height >= 0) {
                    passHeight = true;
                } else {
                    System.out.println("La estatura tiene que ser positiva");
                }

            } catch (Exception e) {
                System.out.println("Error al obtener la altura");
                scanner.nextLine();
            }
        }

        // Weight

        double weight = 0;
        boolean passWeight = false;

        while (!passWeight) {
            try {
                System.out.print("Ingrese su peso en kg: ");
                weight = scanner.nextDouble();
                scanner.nextLine();
                if (weight >= 0) {
                    passWeight = true;
                } else {
                    System.out.println("El peso tiene que ser positivo");
                }

            } catch (Exception e) {
                System.out.println("Error al obtener el peso");
                scanner.nextLine();
            }
        }

        // Plan
        String selectedPlan = "";
        int selectBasePrice = 0;

        String[] plans = { "Basic", "Plus", "Premium" };
        int[] plansBasePrice = { 80, 120, 180 };

        int choice = 0;
        boolean passPlan = false;

        while (!passPlan) {
            System.out.println("Seleccione uno de los siguientes planes: ");
            System.out.println("1.Basic");
            System.out.println("2.Plus");
            System.out.println("3.Premium");

            try {
                choice = scanner.nextInt();
                scanner.nextLine();

                if (choice >= 0 && choice <= 3) {
                    passPlan = true;
                    selectedPlan = plans[choice - 1];
                    selectBasePrice = plansBasePrice[choice - 1];
                } else {
                    System.out.println("Error, solo puedes elegir entre 1 y 3");
                }

            } catch (Exception e) {
                System.out.println("Error al ingresar la opcion.");
                scanner.nextLine();
            }
        }

        // First time

        boolean firstTime = false;
        String firstTimeRespone;

        boolean passFirstTime = false;

        while (!passFirstTime) {

            System.out.println("¿Es tu primera vez en el gym? (si/no)");
            try {
                firstTimeRespone = scanner.nextLine();

                if (firstTimeRespone.equals("si")) {
                    firstTime = true;
                    passFirstTime = true;
                } else if (firstTimeRespone.equals("no")) {
                    passFirstTime = true;
                    firstTime = false;
                } else {
                    System.out.println("Solo puedes responder si o no");
                }

            } catch (Exception e) {
                System.out.println("Error al obtener la respuesta");
            }

        }

        // Final result
        System.out.println("===================");
        System.out.println("===================");

        if (age < 18) {
            System.out.println("Requiere autorizacion de acudiente");
        }

        int discount = 0;

        if (age >= 16 && age <= 25) {
            discount += 10;
        }

        if (firstTime) {
            discount += 10;
        }
        System.out.println("Tu nombre es " + name);
        System.out.println("Tu plan elegido es " + selectedPlan);

        double bmi = weight / (height * height);
        String category;

        if (bmi < 18.5) {
            category = "Bajo peso";
        } else if (bmi >= 18.5 && bmi <= 24.9) {
            category = "Normal";
        } else if (bmi >= 25 && bmi <= 29.9) {
            category = "Sobrepeso";
        } else {
            category = "Obesidad";
        }

        double finalPrice = selectBasePrice * ((100.0 - discount) / 100.0);

        System.out.println("Precio base $" + selectBasePrice);
        System.out.println("Descuento aplicado " + discount + "%");
        System.out.println("Precio final $" + finalPrice);
        System.out.println("Tu categoria de BMI es " + category);

    }
}