package tree;

import java.util.LinkedList;
import java.util.Queue;

import tree.findinfg_height_of_a_node.Node;

public class Level_Order_Traversal {
static class Node{
	int data;
	Node left;
	Node right;
	
	Node(int data){
		this.data=data;
		left=null;
		right=null;
	}
	public static Node level_order(Node root) {
		if(root==null)
			return null;
		Queue<Node>queue=new LinkedList<Node>(); 
		queue.add(root);
		while(!queue.isEmpty()) {
			Node current=queue.poll();
			System.out.print(current.data+" ");
			if(current.left!=null) {
				queue.add(current.left);
			}
			if(current.right!=null) {
				queue.add(current.right);
			}
			System.out.println();
		}
		return root;
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(15);
		root.left.left=new Node(4);
		root.left.right=new Node(6);
		root.right.left=new Node(7);
		root.right.right=new Node(8);
		level_order(root);
	}
}
}
