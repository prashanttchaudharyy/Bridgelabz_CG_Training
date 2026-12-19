import java.util.Scanner;
public class QuadraticEquationSolver {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a Quadratic Equation");
            sc.close();
            return;
        }

        double discriminant = b * b - 4 * a * c;

        if (discriminant > 0) {

            double root1 = (-b + Math.sqrt(discriminant)) / (2 * a);
            double root2 = (-b - Math.sqrt(discriminant)) / (2 * a);

            System.out.printf(
                "Discriminant: %.2f | Nature: Two Real Roots%n",
                discriminant
            );

            System.out.printf(
                "Root 1: %.2f | Root 2: %.2f%n",
                root1, root2
            );

        } else if (discriminant == 0) {

            double root = -b / (2 * a);

            System.out.printf(
                "Discriminant: %.2f | Nature: Repeated Real Root%n",
                discriminant
            );

            System.out.printf("Root: %.2f%n", root);

        } else {

            System.out.printf(
                "Discriminant: %.2f | Nature: Complex (No Real Roots)%n",
                discriminant
            );
        }

        sc.close();
    }
}

