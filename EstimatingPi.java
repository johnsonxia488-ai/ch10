public class EstimatingPi {
    public static void main(String[] args) {
        Fraction2 MILU = new Fraction2(355, 113);
        final double EPSILON = Math.abs(Math.PI - MILU.toDouble());

        Fraction2 approx = new Fraction2(3, 1);

        while (Math.abs(Math.PI - approx.toDouble()) >= EPSILON) {
            if (approx.toDouble() < Math.PI) {
                approx.setNum(approx.getNum() + 1);
            } else {
                approx.setDenom(approx.getDenom() + 1);
            }
        }
        System.out.println("Found fraction: " + approx);
    }
}


