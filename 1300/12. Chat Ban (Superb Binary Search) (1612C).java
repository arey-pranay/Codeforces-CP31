import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      long k = sc.nextLong();
      long x = sc.nextLong();
      //x =  
      long messages = 2*k - 1;
      long totalEmotes = sumTill(k) + sumTill(k-1);    
      long ans = find(1,messages,k,x,totalEmotes,0);
      System.out.println(ans);
    }
  }
  private static long sumTill(long k){
    return k*(k+1)/2;
  }
 public static long find(long low,long high, long k, long x, long total, long ans){  
    if(low>high) return ans;
    long mid = low + (high-low)/2; //4
    long sum = 0;
    if(mid > k) sum = total - sumTill(2*k-1 - (mid-1)); 
    else sum = sumTill(mid-1);
    if(sum < x) return find(mid+1, high, k, x, total, mid);
    else return find(low, mid-1, k, x, total, ans);
    // jb sum me se x nhi hata skte, then return mid;
 }
}
//4 7



// k means the side of triangle
// if k = 3 => number of messages = 2k-1 = 5
// 1 + 2 + 3 + 2 + 1 is the total number of emotes
// 3
// 4
// 1
// 4
// 3
// 1
// 1608737403
// . 
// . .
// . . .
// . .
// .
