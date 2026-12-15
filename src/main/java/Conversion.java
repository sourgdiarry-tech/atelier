public class Conversion {

    public static final double TAUX = 655.957;

    /** Convertit des francs CFA en euros. */
    public double francsVersEuros(double francs) {
        return francs / TAUX;
    }
}
