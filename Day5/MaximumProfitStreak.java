import java.util.*;

public class MaximumProfitStreak {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
/*
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        } 
*/
        int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5};

        int currSum = arr[0];
        int maxSum = arr[0];

        for(int i=1 ; i<arr.length ; i++){

            currSum = Math.max(arr[i], currSum + arr[i]);
            maxSum = Math.max(maxSum,currSum);
        }

        System.out.println(maxSum);
        sc.close();
    }
    
}
