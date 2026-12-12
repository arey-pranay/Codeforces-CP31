import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc =new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();      
      System.out.println(solve(n) ? "YES":"NO");
    }
  }
  private static boolean solve(long n){
    for(long k=2; k*k < n; k++){  // kyuki k + k^2 to  krna hi hai
      long sum = 1+k;
      long pow = k*k; // because just 1+k is not allowed, minimuum starting is 1 + k + k^2
      while(sum<n){
        sum += pow;
        if(sum == n) return true;
        pow *= k;
      }
    }
    return false;
  }
}
