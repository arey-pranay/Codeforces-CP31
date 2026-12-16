// Let's think about the combined OR, and then try to find if there is any element that doesn't contribute anything unique by itself.
//   If no, then all numbers provide unique bits, so none can be removed
//   If yes, then we can create subsequences from the numbers except the redundant number
// So we just need to find the existence of a number that doesn't contribute any unique bit. (we don't even need to calculate the actual OR)

// store har ek bit ki frequency, fir checck har ek number again
// jis bhi number ke saare bits already koi aur contribute kr skta hai, wo number redundant hai, we can remove it from the arr without changing the OR of the arr

// 3
// 2 1 5
// 2 2 4
// 2 1 4
// arr[0] | arr[1] = 110110
// arr[0] | arr[1] | arr[2] = 110110
  
import java.util.*;
public class Main{
  public static void main (String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();
      HashMap<Integer,Integer>freq = new HashMap<>();
      List<int[]> arr = new ArrayList<>();
      for(int i=0;i<n;i++){
        int k = sc.nextInt();
        int[] temp = new int[k];
        for(int j=0;j<k;j++){
          temp[j] = sc.nextInt();
          freq.put(temp[j],freq.getOrDefault(temp[j],0)+1);
        }
        arr.add(temp);
      }
      boolean canRemove = true;
      for(int[] temp : arr){
          canRemove = true;
        for(int bit : temp){
          if(freq.get(bit) == 1) canRemove = false;
          if(canRemove==false) break;
        }
        if(canRemove==true) break;
      }
      System.out.println(canRemove ? "YES" : "NO");
    }
  }
}

