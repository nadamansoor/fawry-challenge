public class violation {

        private String message;
        private int fine;

        public violation(String message, int fine) {
            this.message = message;
            this.fine = fine;
        }

        public String getMessage() {
            return message;
        }

        public int getFine() {
            return fine;
        }
    }

