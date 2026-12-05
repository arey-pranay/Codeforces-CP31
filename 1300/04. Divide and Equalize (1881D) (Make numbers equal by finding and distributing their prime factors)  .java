import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-- > 0){
      int n = sc.nextInt();
      HashMap<Integer, Integer> hm = new HashMap<>();
      for(int i=0;i<n;i++){
        int x = sc.nextInt();
        factorize(x,hm);
      }
      boolean found = true;
      for(int val : hm.values()) if(val%n != 0) found = false;
      System.out.println(found ? "YES" : "NO");
    }
  }
  private static void factorize(int num, HashMap<Integer,Integer> hm){
      for (int cand = 2; cand * cand <= num; cand++) {
          while (num % cand == 0) {
              hm.put(cand, hm.getOrDefault(cand, 0) + 1);
              num /= cand;
          }
      }
      if(num > 1) hm.put(num, hm.getOrDefault(num, 0) + 1);
  }
}
