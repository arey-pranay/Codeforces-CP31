import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt(); // number of caves
      List<int[]> mons = new ArrayList<>(); // list of caves, with their monsters' armors
      int minStart = 0; // the min power to conquer all monsters
      for(int i=0;i<n;i++) {
        int m = sc.nextInt(); // monsters in the cave
        int[] temp = new int[m];
        for(int j=0;j<m;j++){
          temp[j] = sc.nextInt(); // armor of each monster
        }
        mons.add(new int[]{needToCross(temp),m});
      }
      Collections.sort(mons, (a,b)-> a[0]-b[0]); // sorting based on min entr
      int ans = mons.get(0)[0];
      int totalGain = 0;
      for(int i = 0; i< mons.size(); i++){
        int entry = mons.get(i)[0];
        int sz = mons.get(i)[1];
        int pow = ans + totalGain;
        if(pow < entry) ans +=  entry - pow;
        totalGain += sz;
      }
      System.out.println(ans);
    }
  }
  private static int needToCross(int[] arr){
    int need = 0;
    for(int i=0;i<arr.length;i++) need = Math.max(need,(arr[i] + 1) - i); // jp monster hai usse 1 zyada chahiye, but humko, due to the position, already i power mil chuki hai.
    return need;
  }
}

// 2
// 1
// 1 42
// 2
// 3 10 18 8 =>11 18,7  =>18  (min starting)
  
// 2 12 11  =>  13, 11    => 13 (min starting)

//   15
// 13 => 16 se start

// 13 + 2 >= 15 // minStart + gain due to length >= nextBest

// 2
// 1
// 1 42
// 2
// 3 10 18 8 =>11 18,7  =>18  (min starting)
  
// 2 12 11  =>  13, 11    => 13 (min starting)

//   15
// 13 => 16 se start

// 13 + 2 >= 15 // minStart + gain due to length >= nextBest
