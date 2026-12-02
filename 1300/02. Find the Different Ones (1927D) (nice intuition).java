import java.util.*;
public class Main{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t  = sc.nextInt();
    while(t-->0){
      int n = sc.nextInt();
      int[] arr = new int[n+1];
      int[] diff = new int[n+1]; diff[1] = -1;
      for(int i =1;i<=n;i++) {
        arr[i] = sc.nextInt();
        if(i>1 && arr[i]!=arr[i-1]) diff[i] = i-1;
        else diff[i] = diff[i-1];
      }
      int q = sc.nextInt();
      for(int i = 0;i<q;i++){
        int[] query = new int[2];
        query[0] = sc.nextInt();
        query[1] = sc.nextInt();
        solveQuery(query, diff, arr);
      }
      System.out.println();
    }
  }
  private static void solveQuery(int[] q,int[] diff,int arr[]){
    int l = q[0], r = q[1];
    if(arr[l]!=arr[r]) System.out.println(l+" "+r);
    else {
      int d1 = diff[l], d2 = diff[r];
      if(d1!=d2) System.out.println(l+" "+ d2);
      else System.out.println(-1+" "+ -1);
    }
  }
} 
