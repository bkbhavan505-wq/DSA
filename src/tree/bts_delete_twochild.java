package tree;

import tree.bts_delete_onechild.Node;

public class bts_delete_twochild {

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
		  public static Node bts_delete_twochild(Node root,int key) {
			  
			  if(root==null)
				  return root;
			  
			  if(key<root.data) {
				   root.left=bts_delete_twochild(root.left,key);
				   return root;
			  }
			  else if(key>root.data) {
				  root.right=bts_delete_twochild(root.right, key);
				  return root;
			 }
			// Found the node

			// Case 1: Leaf node
			  if(root.left==null && root.right==null) {
				  return null;
			  }
			  //case2
			  if(root.left!=null && root.right==null) {
				  return root.left;
			  }
			  //case3
			  if(root.left==null && root.right!=null) {
				  return root.right;
			  }
			  //case4
			Node successor=minimum(root.right);
			root.data=successor.data;
			root.right=bts_delete_twochild(root.right,successor.data);
			System.out.println(root.data);
			return root;
			 
		  }

		  public static Node minimum(Node root) {
			  if(root==null) {
				  return root;
			  } 
				  if(root.left==null) {
					  return root;
				  }
				  return minimum(root.left);
		  }
		  public static void inorder(Node root) {
			    if (root == null)
			        return;

			    inorder(root.left);
			    System.out.print(root.data + " ");
			    inorder(root.right);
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
			  int key=40;
			  Node nochild=bts_delete_twochild(root,key); 
			  System.out.println("leaf node"+key+" is deleted");
			  inorder(root);
			  
		  }
}
