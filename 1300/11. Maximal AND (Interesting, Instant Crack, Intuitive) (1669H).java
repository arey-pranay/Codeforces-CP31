import java.util.*;
public class main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();
      int k = sc.nextInt();
      long count[] = new long[31];
      for(int i = 0;i<n;i++){
        long x = sc.nextLong();
        int places = (int)(Math.log(x)/Math.log(2)) + 1;
        for(int j=0;j<places;j++){
          long bit = x&1;
         x>>=1;
          count[j] += bit;
        }
      }
      long ans = 0;
      for(int i=30; i>=0; i--) if(n-count[i] <= k){k -= n-count[i]; ans += Math.pow(2,i);}
      System.out.println(ans);
    }
  }
}
