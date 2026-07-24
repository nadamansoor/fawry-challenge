//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        radar radar = new radar();

        radar.addRule(new speed_rule("Truck", 60));
        radar.addRule(new speed_rule("Private", 80));
        radar.addRule(new speed_rule("Eyad Motorcycle", 20));
        radar.addRule(new seatbelt_rule());

        viecle v1 = new viecle(
                "ABC123",
                "24/7/2026",
                "Private",
                94,
                false
        );

        viecle v2 = new viecle(
                "XYZ555",
                "24/7/2026",
                "Truck",
                70,
                true
        );

        // Check first vehicle
        fine fine1 = radar.observe(v1);

        if (fine1 != null) {
            fine1.printFine();
        } else {
            System.out.println("No violations for " + v1.getPlateNumber());
        }

        // Check second vehicle
        fine fine2 = radar.observe(v2);

        if (fine2 != null) {
            fine2.printFine();
        } else {
            System.out.println("No violations for " + v2.getPlateNumber());
        }

        System.out.println();
        radar.getAllFines();

        System.out.println();
        radar.getViolatedRules();
    }
    }