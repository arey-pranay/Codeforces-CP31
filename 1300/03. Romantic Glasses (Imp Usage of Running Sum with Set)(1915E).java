import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    // we can think of this as- humko net combined running sum ko 0 bnana hai. so we get points on odd, and lose points on even
    while(t-->0){
      long n = sc.nextLong();
      Set<Long> sums = new HashSet<>();
      long sum = 0;
      boolean ans = false;
      for(int i = 1;i<=n;i++){
        sums.add(sum);
        long x = sc.nextInt();
        if(i%2 == 0) x = -x;
        sum += x;
        if(sums.contains(sum)) ans = true;  // jitna sum 0 se door hai, utna hum agr uda skte hai by excluding something, then we have a valid subarray
         // humaare paas itna sum uda dene ka option aa gya hai, by excluding yahan tk ke elements

      }
      System.out.println(ans==true ? "YES" : "NO");
    }
  }
}
// 1 2 11 4 1 5 1 2

// + (1 11 1 1)
// - (2 4  5 2)


// sums = [0, 1, {-1, 10, 6, 7, 2, 3, 1} YES
// sums = [1]
