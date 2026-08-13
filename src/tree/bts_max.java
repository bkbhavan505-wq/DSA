package tree;

public class bts_max {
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
		  public static Node bts_maximum(Node root) {
			  
			  if(root==null)
				  return root;
			  
			  if(root.right==null) {
				  return root;
			  }
			 
				  return bts_maximum(root.right);
		  }
		  
		  public static void main(String[] args) {
			  
			  Node root=new Node(25);
			  root.left=new Node(10);
			  root.right=new Node(40);
			  root.left.left=new Node(5);
			  root.left.right=new Node(15);
			  root.right.left=new Node(30);
			  root.right.right=new Node(50);
			  
			  Node max=bts_maximum(root); 
			  System.out.println(max.data);
		  }

}
