import java.util.*;
public class Main{

  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();
      int W = sc.nextInt();
      int arr[] = new int[n];
      int freq [] = new int[32];
      TreeSet<Integer> valid = new TreeSet<>();
      for(int i =0;i<n;i++){ 
        // 4 = 2 => 100. 8 = 3 => 1000
        arr[i] = sc.nextInt();
        valid.add(arr[i]);

        freq[Integer.numberOfTrailingZeros(arr[i])]++;
      }  
      int height = 0;
      while(n>0){
        int remWidth = W;
        while(remWidth > 0){
          Integer bestWidth = valid.floor(remWidth); // 16 should give back 8
          if(bestWidth == null) break;
          int bestPower = Integer.numberOfTrailingZeros(bestWidth);
          if(freq[bestPower]== 1) valid.remove(1<<bestPower);
          freq[bestPower]--;
          remWidth -= bestWidth;
          n--;
        }
        height++;
      }
      System.out.println(height);
    }
  }
}

