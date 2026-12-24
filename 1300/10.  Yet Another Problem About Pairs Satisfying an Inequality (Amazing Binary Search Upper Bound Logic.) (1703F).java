import java.util.*;
public class Main{
  public static void main(String[]args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    
    while(t-->0){
      int n  = sc.nextInt();
      List<Integer> arr = new ArrayList<>();
      List<Integer> eligibleInd = new ArrayList<>();
      
      for(int i = 1;i<=n;i++){
        int x = sc.nextInt();
        if(i>x){
          arr.add(x);
          eligibleInd.add(i);
        }
      }
      Collections.sort(arr);
      int sz = eligibleInd.size();
      int low = 0;
      long ans = 0;
      for(int ind : eligibleInd){
        int ub = upperBound(ind,arr,low, sz-1);
        ans+=sz-ub;
        low = ub;
      }
      System.out.println(ans);
    }
  } 
  private static int upperBound(int target,List<Integer>arr, int low, int high){
     int ub = high + 1;
     while(low <= high){
        int mid = low + (high - low) / 2;
        if(arr.get(mid) > target){
            ub = mid;
            high = mid - 1;
        } else {
            low = mid + 1;
        }
     }
    return ub;
  }
}
