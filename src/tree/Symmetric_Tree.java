package tree;

import tree.identical_tree.Node;

public class Symmetric_Tree {


	static class Node{
		int data;
		Node right;
		Node left;
		
		Node(int data){
			this.data=data;
			left=null;
			right=null;
		}
	}
	public static boolean ismirror(Node root) {
		return isidentical_tree(root.left, root.right);
	}
	public static boolean isidentical_tree(Node root1,Node root2) {
		
		if(root1 ==null && root2 ==null)
			return true;
		
		if(root1 ==  null && root2 !=null)
			return false;
		
			
			if(root1.data != root2.data) 
				return false;
		
			return isidentical_tree(root1.left, root2.left) && isidentical_tree(root1.right, root2.right);
			
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(10);
		root.left.left=new Node(5);
		root.left.right=new Node(20);
		root.right.left=new Node(5);
		root.right.right=new Node(20);
		
		boolean res=ismirror(root);
		System.out.println(res);
	}
}
