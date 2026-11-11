package mg.eni.triangle;

/**
 * Point d'entree de l'application.
 * Permet de tester l'image Docker : docker run --rm <image> 3 3 3
 */
public class App {

    public static void main(String[] args) {
        double a = args.length > 0 ? Double.parseDouble(args[0]) : 3;
        double b = args.length > 1 ? Double.parseDouble(args[1]) : 3;
        double c = args.length > 2 ? Double.parseDouble(args[2]) : 3;

        Triangle t = new Triangle(a, b, c);

        System.out.println("=== TP2 - Application Triangle ===");
        System.out.println(t);
        System.out.println("Valide     : " + t.estValide());
        System.out.println("Perimetre  : " + t.perimetre());
        System.out.printf("Aire       : %.3f%n", t.aire());
    }
}
