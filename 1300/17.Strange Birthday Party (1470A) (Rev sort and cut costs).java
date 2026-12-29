import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            int[] k = new int[n];
            int[] cost = new int[m];

            for (int i = 0; i < n; i++)
                k[i] = sc.nextInt();

            for (int i = 0; i < m; i++)
                cost[i] = sc.nextInt();

            Arrays.sort(k);

            long total = 0L;
            int j = 0;

            for (int i = n - 1; i >= 0; i--) {
                int curr = k[i] - 1;

                if (j < m && j < curr) {
                    total += cost[j];
                    j++;
                } else {
                    total += cost[curr];
                }
            }

            System.out.println(total);
        }

        sc.close();
    }
}
