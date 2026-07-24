public class seatbelt_rule implements rule {

        @Override
        public violation check(viecle vehicle) {

            if (!vehicle.isSeatbeltFastened()) {
                return new violation("Seatbelt not fastened", 100);
            }

            return null;
        }
    }

