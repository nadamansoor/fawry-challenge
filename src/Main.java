//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        radar radar = new radar();

        radar.addRule(new speed_rule());
        radar.addRule(new seatbelt_rule());

        viecle v1 = new viecle(
                "ABC123",
                "24/7/2026",
                "Private",
                94,
                false);

        viecle v2 = new viecle(
                "XYZ555",
                "24/7/2026",
                "Truck",
                70,
                true);

        radar.observe(v1);
        radar.observe(v2);

        radar.getAllFines();

        radar.getViolatedRules();        // to see how IntelliJ IDEA suggests fixing it.
    }
}