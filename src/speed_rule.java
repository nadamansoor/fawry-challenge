public class speed_rule implements rule
{
        @Override
        public violation check(viecle vehicle) {

            if (vehicle.getCarType().equalsIgnoreCase("Truck")
                    && vehicle.getSpeed() > 60) {

                return new violation("Truck exceeded speed limit", 300);
            }

            if (vehicle.getCarType().equalsIgnoreCase("Private")
                    && vehicle.getSpeed() > 80) {

                return new violation("Private car exceeded speed limit", 300);
            }

            return null;
        }
    }
