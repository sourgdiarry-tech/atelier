public class CalculTarif {

    /** Prix d un ticket : zone (1 a 3), age, statut etudiant. */
    public int prix(int zone, int age, boolean etudiant) {
        if (age < 0) {
            throw new IllegalArgumentException("Age negatif : " + age);
        }
        int base = switch (zone) {
            case 1 -> 200;
            case 2 -> 400;
            case 3 -> 600;
            default -> throw new IllegalArgumentException("Zone inconnue : " + zone);
        };
        if (age < 5) {
            return 0;
        }
        if (age >= 60) {
            return base / 2;          // 50 % : la plus forte reduction
        }
        if (etudiant) {
            return base * 75 / 100;   // 25 %
        }
        return base;
    }
}
