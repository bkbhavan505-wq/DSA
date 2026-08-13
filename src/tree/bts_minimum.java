package tree;

public class bts_minimum {
 static class Node{
	 int data;
	 Node right;
	 Node left;
	 
	  Node(int data) {
		 
		  this.data=data;
		  this.left=null;
		  this.right=null;
	 }
 }
	  public static Node bts_minimum(Node root) {
		  
		  if(root==null)
			  return root;
		  
		  if(root.left==null) {
			  return root;
		  }
		 
			  return bts_minimum(root.left);
	  }
	  
	  public static void main(String[] args) {
		  
		  Node root=new Node(25);
		  root.left=new Node(10);
		  root.right=new Node(30);
		  root.left.left=new Node(5);
		  root.left.right=new Node(15);
		  root.right.left=new Node(20);
		  root.right.right=new Node(40);
		  
		  Node min=bts_minimum(root); 
		  System.out.println(min.data);
	  }
}
