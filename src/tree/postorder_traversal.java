package tree;

import tree.perorder_traversal.Node;

public class postorder_traversal {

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
	public static void binary_search(Node root) {
		if(root==null) {
			return;
		}
		
		binary_search(root.left);
		binary_search(root.right);
		System.out.print(root.data+" ");
		
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(15);
		root.left.left=new Node(4);
		root.left.right=new Node(6);
		root.right.left=new Node(7);
		root.right.right=new Node(8);
		
		binary_search(root);
	}
}
