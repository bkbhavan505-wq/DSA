package tree;

import tree.findinfg_height_of_a_node.Node;

public class find_the_diameter_of_a_node {
static int maxdiameter=0;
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
	public static int diameter(Node root) {
		int diameter=0;
		int left_diameter=0;
		int right_diameter=0;
		if(root==null)
			return 0;
		
			left_diameter=diameter(root.left);
			right_diameter=diameter(root.right);
			diameter=left_diameter+right_diameter+1;
			maxdiameter=Math.max(maxdiameter, diameter);
			return Math.max(left_diameter, right_diameter)+1;
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(15);
		root.left.left=new Node(4);
		root.left.right=new Node(6);
		root.right.left=new Node(7);
		root.right.right=new Node(8);
		diameter(root);
		System.out.println(maxdiameter);
	}
}
