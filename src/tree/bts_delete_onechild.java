package tree;

public class bts_delete_onechild {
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
				  public static Node bts_delete_onechild(Node root,int key) {
					  
					  if(root==null)
						  return root;
					  
					  if(key<root.data) {
						   root.left=bts_delete_onechild(root.left,key);
						   return root;
					  }
					  else if(key>root.data) {
						  root.right=bts_delete_onechild(root.right, key);
						  return root;
					 }
					// Found the node

					// Case 1: Leaf node
					if (root.left == null && root.right == null)
					    return null;

					// Case 2: Only left child
					if (root.left != null && root.right == null)
					    return root.left;

					// Case 3: Only right child
					if (root.left == null && root.right != null)
					    return root.right;
					
					
					return root; 
				  }

				  public static void main(String[] args) {
					  
					  Node root=new Node(25);
					  root.left=new Node(10);
					  root.right=new Node(40);
					  root.left.left=new Node(5);
					  root.left.right=new Node(15);
					  root.right.left=new Node(30);
					  root.right.right=new Node(50);
					  root.left.left.left=new Node(3);
					  int key=5;
					  Node nochild=bts_delete_onechild(root,key); 
					  System.out.println("leaf node"+key+" is deleted");
					  
				  }
}
