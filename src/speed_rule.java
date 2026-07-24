public class speed_rule implements rule
{
    private String carType;
    private int maxSpeed;

    public speed_rule(String carType, int maxSpeed) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
    }

    @Override
    public violation check(viecle vehicle) {

        if (vehicle.getCarType().equalsIgnoreCase(carType)
                && vehicle.getSpeed() > maxSpeed) {

            return new violation(carType + " exceeded speed limit", 300);
        }

        return null;
    }
    }