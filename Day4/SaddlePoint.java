package Day4;

import java.util.Scanner;

public class SaddlePoint {
     public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] arr = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        /* for example :
                        [3   7    8]
                        [9   11  13]
                        [15  16  17]
        */

        for(int i=0; i<m ;i++){
            for(int j=0 ; j<n ; j++){
                int min = arr[i][j];
                int max = arr[i][j];
                for (int k = 0; k < n; k++) {
                    if (arr[i][k] < min) {
                        min = arr[i][k];
                    }
                }

                for (int k = 0; k < m; k++) {
                    if (arr[k][j] > max) {
                        max = arr[k][j];
                    }
                }

                if(arr[i][j] == min && arr[i][j] == max) {
                    System.out.println("Saddle Point is : " + min);
                    sc.close();
                    return;
                }
            }
        }
        sc.close();
    }
}


/* Another Solution Provided by Sir

public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int m = sc.nextInt();
        int n = sc.nextInt();

        int[][] arr = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        for (int r = 0; r < m; r++) {

            int minC = 0;

            for (int c = 1; c < n; c++) {
                if (arr[r][c] < arr[r][minC]) {
                    minC = c;
                }
            }

            int val = arr[r][minC];
            boolean colMax = true;

            for (int rr = 0; rr < m; rr++) {
                if (arr[rr][minC] > val) {
                    colMax = false;
                    break;
                }
            }

            if (colMax) {
                System.out.println("Saddle Point: " + val
                        + " at (Row " + (r + 1)
                        + ", Col " + (minC + 1) + ")");

                sc.close();
                return;
            }
        }

        System.out.println("No Saddle Point");

        sc.close();
    }

*/