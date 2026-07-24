import java.util.ArrayList;
import java.util.List;


class fine {
    private String plateNumber;
    private List<violation> violations;
    private int totalAmount;

    public fine(String plateNumber, List<violation> violations) {

        this.plateNumber = plateNumber;
        this.violations = violations;

        totalAmount = 0;

        for (violation v : violations) {
            totalAmount += v.getFine();
        }
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public int getTotalAmount() {
        return totalAmount;
    }

    public void printFine() {

        System.out.println("Traffic fine for car " + plateNumber);

        for (violation v : violations) {
            System.out.println(v.getMessage() + " : " + v.getFine() + " EGP");
        }

        System.out.println("Total = " + totalAmount + " EGP");
    }
    }