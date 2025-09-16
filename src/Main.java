

import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static String name;
    static int age;
    static String email;
    static String address;
    static String phone;
    static double height;
    static double weight;
    static LocalDate birthday;

    public static void main(String[] args) {
        printMenu();
        setName();
        setAge();
        setEmail();
        setAddress();
        setPhone();
        setHeight();
        setWeight();
        setBirthday();

        printProfile();
        System.out.println("Afsluiten. Tot ziens!");
    }

    private static void printMenu() {
        System.out.println("======================================");
        System.out.println("Welkom bij de profiel app");
        System.out.println("Deze app zal het volgende uitvoeren:");
        System.out.println(" 1  - Vul naam in");
        System.out.println(" 2  - Vul leeftijd in");
        System.out.println(" 3  - Vul e-mail in");
        System.out.println(" 4  - Vul adres in");
        System.out.println(" 5  - Vul telefoonnummer in");
        System.out.println(" 6  - Vul lengte in (cm)");
        System.out.println(" 7  - Vul gewicht in (kg)");
        System.out.println(" 8  - Vul verjaardag in (bonus)");
        System.out.println(" 9  - Toon profiel");
    }

    private static void printProfile() {
        System.out.println();
        System.out.println("----- PROFIEL -----");
        System.out.println("Naam: " + name);
        System.out.println("Leeftijd: " + age + " jaar");
        System.out.println("E-mail: " + email);
        System.out.println("Adres: " + address);
        System.out.println("Telefoon: " + phone);
        System.out.println("Lengte: " + height + " cm");
        System.out.println("Gewicht: " + weight + " kg");
        if (birthday != null) {
            System.out.println("Verjaardag: " + birthday.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        }
        calculateBMI();
        System.out.println("-------------------");
    }

    private static void setName() {
        System.out.print("Voer je volledige naam in: ");
        String input = scanner.nextLine().trim();
        name = input;
        System.out.println("Naam opgeslagen: " + name);
    }

    private static void setAge() {
        System.out.print("Voer je leeftijd in: ");
        int input = scanner.nextInt();
        scanner.nextLine();
        age = input;
        System.out.println("Leeftijd opgeslagen: " + age + " jaar");
    }

    private static void setEmail() {
        System.out.print("Voer je e-mailadres in: ");
        String input = scanner.nextLine().trim();
        email = input;
        System.out.println("E-mail opgeslagen: " + email);
    }

    private static void setAddress() {
        System.out.print("Voer je adres in: ");
        String input = scanner.nextLine().trim();
        address = input;
        System.out.println("Adres opgeslagen: " + address);
    }

    private static void setPhone() {
        System.out.print("Voer je telefoonnummer in: ");
        String input = scanner.nextLine().trim();
        phone = input;
        System.out.println("Telefoonnummer opgeslagen: " + phone);
    }

    private static void setHeight() {
        System.out.print("Voer je lengte in (cm): ");
        double input = scanner.nextDouble();
        scanner.nextLine();
        height = input;
        System.out.println("Lengte opgeslagen: " + height + " cm");
    }

    private static void setWeight() {
        System.out.print("Voer je gewicht in (kg): ");
        double input = scanner.nextDouble();
        scanner.nextLine();
        weight = input;
        System.out.println("Gewicht opgeslagen: " + weight + " kg");
    }

    private static void setBirthday() {
        System.out.print("Voer je verjaardag in (dd-MM-yyyy): ");
        String input = scanner.nextLine().trim();
        try {
            birthday = LocalDate.parse(input, DateTimeFormatter.ofPattern("dd-MM-yyyy"));
            System.out.println("Verjaardag opgeslagen: " + birthday.format(DateTimeFormatter.ofPattern("dd-MM-yyyy")));
        } catch (Exception e) {
            System.out.println("Ongeldige datum formaat. Verjaardag niet opgeslagen.");
        }
    }

    private static void calculateBMI() {
        double heightInMeters = height / 100;
        double bmi = weight / (heightInMeters * heightInMeters);
        System.out.println("Je BMI is: " + String.format("%.1f", bmi));
    }
}