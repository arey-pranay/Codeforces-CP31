import java.util.*;
public class Main{

  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();
      int W = sc.nextInt();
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
          Integer bestWidth = valid.floor(remWidth); // 15 should give back 8 from the valid indices
          if(bestWidth == null) break; // no number is smaller than remWidth
          int bestPower = Integer.numberOfTrailingZeros(bestWidth);
          if(freq[bestPower]-- == 0) valid.remove(1<<bestPower);
          remWidth -= bestWidth;
          n--;
        }
        height++;
      }
      System.out.println(height);
    }
  }
}
  
// 2
// 5 16
// 1 2 8 4 8
// 6 10
// 2 8 8 2 2 8


// 512 16 16 16 16 8 8 8 8 8 4 4 4 4 4
//   16 8 4
//   w=20


  
  
// 2
// 5 16
// 1 2 8 4 8
// 6 10
// 2 8 8 2 2 8


// 512 16 16 16 16 8 8 8 8 8 4 4 4 4 4
//   16 8 4
//   w=20


  
