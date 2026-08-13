package tree;

import tree.count_the_number_of_nodes.Node;

public class sum_of_all_the_node_in_a_binary_tree {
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
	public static int sum(Node root) {
		int left_sum=0;
		int right_sum=0;
		if(root==null)
			return 0;
			left_sum=left_sum+sum(root.left);
			right_sum=right_sum+sum(root.right);
			return left_sum+right_sum+root.data ;
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(15);
		root.left.left=new Node(4);
		root.left.right=new Node(6);
		root.right.left=new Node(7);
		root.right.right=new Node(8);
		int key=sum(root);
		System.out.println(key);
	}
}
