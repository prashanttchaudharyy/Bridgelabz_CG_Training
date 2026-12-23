import java.util.*;

public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        //int[] arr = {70, 50, 80, 30, 20, 60, 10, 25};

        int min = arr[0];
        int max = 0;
        int buy = 0;
        int sell = 0;

        for (int i = 1; i < n; i++) {
            int p = arr[i] - min;

            if (p > max) {
                max = p;
                buy = min;
                sell = arr[i];
            }

            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Maximum Profit: " + max);

        if (max > 0) {
            System.out.println("Buy Price: " + buy);
            System.out.println("Sell Price: " + sell);
        }

        sc.close();
    }
}