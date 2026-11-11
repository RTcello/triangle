package mg.eni.triangle;

/**
 * TP2 - Classe metier testee par le pipeline Jenkins.
 *
 * Regles :
 *  - un triangle est valide si chaque cote est strictement inferieur
 *    a la somme des deux autres ;
 *  - un triangle est equilateral si les trois cotes sont egaux ;
 *  - isocele si exactement deux cotes sont egaux ;
 *  - scalene sinon.
 */
public class Triangle {

    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    /** Un triangle est constructible si ses cotes respectent l'inegalite triangulaire. */
    public boolean estValide() {
        if (a <= 0 || b <= 0 || c <= 0) {
            return false;
        }
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    /** Retourne "equilateral", "isocele", "scalene" ou "invalide". */
    public String type() {
        if (!estValide()) {
            return "invalide";
        }
        if (a == b && b == c) {
            return "equilateral";
        }
        if (a == b || a == c || b == c) {
            return "isocele";
        }
        return "scalene";
    }

    public double perimetre() {
        return a + b + c;
    }

    /** Aire via la formule de Heron. */
    public double aire() {
        if (!estValide()) {
            return 0;
        }
        double p = perimetre() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public String toString() {
        return String.format("Triangle(%.1f, %.1f, %.1f) -> %s", a, b, c, type());
    }
}
