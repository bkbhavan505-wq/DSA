package tree;

import tree.inorder_traversal.Node;

public class check_if_tree_is_balance {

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
	public static int height(Node root) {
		int max=0;
		int left_height=0;
		int right_height=0;
		if(root==null)
			return 0;
		
			left_height=height(root.left);
			right_height=height(root.right);
			max=Math.max(left_height, right_height);
			return max+1 ;
	}
	public static boolean isbalanced(Node root) {
		if(root==null)
			return true;
		
		int left_body=height(root.left);
		int right_body=height(root.right);
		
		if(Math.abs(left_body-right_body)>1) {
			return false;
		}
		return isbalanced(root.left) && isbalanced(root.right);
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(15);
		root.left.left=new Node(4);
		root.left.right=new Node(6);
		root.right.left=new Node(7);
		root.right.right=new Node(8);
		
		System.out.println(isbalanced(root));
	}
}
