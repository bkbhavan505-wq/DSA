package tree;

import tree.findinfg_height_of_a_node.Node;

public class count_the_number_of_nodes {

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
	public static int count(Node root) {
		int count=0;
		int left_count=0;
		int right_count=0;
		if(root==null)
			return 0;
		
			left_count=count(root.left);
			right_count=count(root.right);
			count=left_count+right_count+1;
			return count ;
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(15);
		root.left.left=new Node(4);
		root.left.right=new Node(6);
		root.right.left=new Node(7);
		root.right.right=new Node(8);
		int key=count(root);
		System.out.println(key);
	}
}
