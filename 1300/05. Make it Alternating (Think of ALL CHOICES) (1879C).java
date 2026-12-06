import java.util.*;
public class Main{
  static long mod = 998244353;
  public static void main(String[] args){
  Scanner sc = new Scanner(System.in);
  int t = sc.nextInt();
  sc.nextLine();
  while(t-->0){
    char[] cArr = sc.next().toCharArray();
    int n = cArr.length;
    long ans = 0; // total deletions
    long ways = 1;
    for(int i=0;i<n;){
      char x = cArr[i];
      int j=i;
      while(j<n && cArr[j]==x) j++;
      int len = j-i; // itni length ki repeated string mili
      ans+= len-1;  // usme se itne characters udaane hai, kyuki 1 hi bachna chahiye
      ways = (ways*len)%mod; // abhi tk ke ways me ye ek aur choice aagyi hai ki in len numbers me se konsa pick krna hai
      i = j;
    }
    long ansFact = 1;
    for(long i=ans;i>0;i--) ansFact= (ansFact*i)%mod; // har ek group ko ek dusre ke saath pick krne ketareeke would be number factorial as we discussed
    ways = (ways*ansFact)%mod;
    System.out.println(ans + " " + ways);
  }
 }
}
