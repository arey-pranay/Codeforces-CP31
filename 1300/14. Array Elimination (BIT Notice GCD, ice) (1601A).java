
import java.util.*;
//
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int[] count = new int[30];
      int n = sc.nextInt();
      
      int gcd = 0;
      for(int i=0;i<n;i++){
        int x = sc.nextInt();
        for(int j=0;j<30;j++) if((x&(1<<j)) != 0) count[j]++;
      }
      for(int i=0;i<30;i++) gcd = gcdOf(gcd,count[i]);
      if(gcd==0) for(int k=1;k<=n;k++) System.out.print(k + " ");
      else for(int k=1;k<=gcd;k++)if(gcd%k == 0) System.out.print(k + " ");
      System.out.println();
    }
  }
    private static int gcdOf(int a, int b){
      if(b==0) return a;
      return gcdOf(b,a%b);
    }
  
}

// 13: 01101
// 7 : 00111
// 25: 11001
// 19: 10011

// k = 2,2,2,2,4 => 1,2. gcd(...) = 2

// 3 5 3 1 7 1

// 011
// 101
// 011
// 001
// 111
// 001

// 2,3,6

// gcd(...) = 1

// 0 0 0 0 0
// 0
// 0
// 0
// 0
// 0



