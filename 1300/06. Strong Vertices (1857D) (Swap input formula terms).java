import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();
      int a[]  = new int[n];
      int b[]  = new int[n];
      int maxDiff = Integer.MIN_VALUE;
      int count = 0;
      List<Integer> l = new ArrayList<>(); 
      for(int i =0;i<2*n;i++){
        if(i<n) a[i]=sc.nextInt();
        else b[i-n]=sc.nextInt();
      }
      for(int i =0;i<n;i++) {
        int diff = a[i]-b[i];
        if(diff==maxDiff){count++; l.add(i+1);}
        else if(diff>maxDiff){count=1; maxDiff=diff; l = new ArrayList<>(); l.add(i+1);}
      }
      System.out.println(count);
      for(int i: l)System.out.print(i+" ");
      System.out.println();
    }
  }
}
