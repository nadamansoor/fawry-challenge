import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class radar {

    private List<rule> rules;
    private List<fine> fines;
    private Map<String, Integer> violatedRules;

    public radar() {
        rules = new ArrayList<>();
        fines = new ArrayList<>();
        violatedRules = new HashMap<>();
    }

    public void addRule(rule rule) {
        rules.add(rule);
    }

    public void observe(viecle vehicle) {

        fine fine = new fine(vehicle.getPlateNumber());

        for (rule r : rules) {

            violation v = r.check(vehicle);

            if (v != null) {

                fine.addViolation(v);

                String ruleName = r.getClass().getSimpleName();

                violatedRules.put(ruleName,
                        violatedRules.getOrDefault(ruleName, 0) + 1);
            }
        }

        if (fine.getTotalAmount() > 0) {
            fines.add(fine);
            fine.printFine();
        }
    }

    public void getAllFines() {

        System.out.println("\nAll Fines");

        for (fine f : fines) {
            System.out.println(f.getPlateNumber() + " -> " + f.getTotalAmount() + " EGP");
        }
    }

    public void getViolatedRules() {

        System.out.println("\nViolated Rules");

        for (String rule : violatedRules.keySet()) {
            System.out.println(rule + " : " + violatedRules.get(rule));
        }
    }

}