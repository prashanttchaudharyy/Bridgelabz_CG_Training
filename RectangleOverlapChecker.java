import java.util.Scanner;

public class RectangleOverlapChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Zone 1 coordinates
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        // Zone 2 coordinates
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();
        double x4 = sc.nextDouble();
        double y4 = sc.nextDouble();

        double overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
        double overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);

        if (overlapWidth > 0 && overlapHeight > 0) {

            double overlapArea = overlapWidth * overlapHeight;

            System.out.printf(
                "Zones Overlap: Yes | Overlap Area: %.0f sq.m%n",
                overlapArea
            );

        } else {
            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
        }

        sc.close();
    }
}