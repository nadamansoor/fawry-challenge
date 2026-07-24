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

    public fine observe(viecle vehicle) {

        List<violation> violations = new ArrayList<>();

        for (rule r : rules) {
            violation v = r.check(vehicle);
            if (v != null) {

                violations.add(v);

                String ruleName = r.getClass().getSimpleName();

                violatedRules.put(ruleName,
                        violatedRules.getOrDefault(ruleName, 0) + 1);
            }
        }

        if (violations.isEmpty()) {
            return null;
        }

        fine fine = new fine(vehicle.getPlateNumber(), violations);
        fines.add(fine);
        return fine;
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