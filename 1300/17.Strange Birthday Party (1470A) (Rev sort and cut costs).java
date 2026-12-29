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


// Fast Scanner Solution for TLE removing.
// import java.io.*;
// import java.util.*;

// public class Main {
//     public static void main(String[] args) throws IOException {
//         FastScanner sc = new FastScanner(System.in);
//         StringBuilder out = new StringBuilder();

//         int t = sc.nextInt();

//         while (t-- > 0) {
//             int n = sc.nextInt();
//             int m = sc.nextInt();

//             int[] k = new int[n];
//             long[] cost = new long[m];

//             for (int i = 0; i < n; i++) {
//                 k[i] = sc.nextInt();
//             }

//             for (int i = 0; i < m; i++) {
//                 cost[i] = sc.nextLong();
//             }

//             Arrays.sort(k);

//             long total = 0;
//             int j = 0;

//             for (int i = n - 1; i >= 0; i--) {
//                 int curr = k[i] - 1;

//                 if (j < curr) {
//                     total += cost[j];
//                     j++;
//                 } else {
//                     total += cost[curr];
//                 }
//             }

//             out.append(total).append('\n');
//         }

//         System.out.print(out);
//     }

//     static class FastScanner {
//         private final InputStream in;
//         private final byte[] buffer = new byte[1 << 16];
//         private int ptr = 0, len = 0;

//         FastScanner(InputStream in) {
//             this.in = in;
//         }

//         private int read() throws IOException {
//             if (ptr >= len) {
//                 len = in.read(buffer);
//                 ptr = 0;
//                 if (len <= 0) return -1;
//             }
//             return buffer[ptr++];
//         }

//         long nextLong() throws IOException {
//             long num = 0;
//             int c;

//             do {
//                 c = read();
//             } while (c <= ' ');

//             while (c > ' ') {
//                 num = num * 10 + c - '0';
//                 c = read();
//             }

//             return num;
//         }

//         int nextInt() throws IOException {
//             return (int) nextLong();
//         }
//     }
// }

