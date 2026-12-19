import java.util.*;
public class Main{
  static class Node{
    int num;
    int color = 0;
    List<Node> children = new ArrayList<>();
    Node(int num){
      this.num = num;
    }

  }
      
  static int ans = 0;
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while(t-->0){
      ans = 0;
      int n = sc.nextInt();
      List<Node> nodes = new ArrayList<>();
      for(int i=0;i<=n;i++) nodes.add(new Node(i));
      //at zero we have putted an unused node
      for(int i=2;i<=n;i++){
        Node child = nodes.get(i);
        int parent = sc.nextInt();
        nodes.get(parent).children.add(child);
      }
      String colors = sc.next();
      //System.out.println(colors);
      for(int i=1;i<=n;i++){
        char color = colors.charAt(i-1);
        Node curr = nodes.get(i);
        curr.color = color == 'W' ? 1 : -1;
        // white mtlb +, black mtlb -
      }
      func(nodes.get(1));
      System.out.println(ans);
    }
  }      
  private static int func(Node root){
    int balance = root.color;
    for(Node child : root.children){
      balance += func(child);
    }
    if(balance==0) ans++;
    return balance;
  }
}
