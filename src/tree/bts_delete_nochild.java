package tree;

public class bts_delete_nochild {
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
			  public static Node bts_delete_nochild(Node root,int key) {
				  
				  if(root==null)
					  return root;
				  
				  if(key<root.data) {
					  return root.left=bts_delete_nochild(root.left,key);
				  }
				  else if(key>root.data) {
					 return root.right=bts_delete_nochild(root.right, key);
				 }
				  System.out.println(root.data);
				  return null; 
			  }
			  
			  public static void main(String[] args) {
				  
				  Node root=new Node(25);
				  root.left=new Node(10);
				  root.right=new Node(40);
				  root.left.left=new Node(5);
				  root.left.right=new Node(15);
				  root.right.left=new Node(30);
				  root.right.right=new Node(50);
				  int key=50;
				  Node nochild=bts_delete_nochild(root,key); 
				  System.out.println("leaf node 50 is deleted");
				  
			  }


}
