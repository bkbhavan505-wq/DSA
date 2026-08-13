package tree;


import java.util.ArrayList;

import tree.lowest_common_ancestor.Node;

public class Root_to_Leaf {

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
	public static void root_to_leaf(Node root,ArrayList<Integer> arr) {
		
		if(root==null)
			return;
		
		
		arr.add(root.data);
		if(root.left==null && root.right==null)
			System.out.println(arr);
		root_to_leaf(root.left,arr);
		root_to_leaf(root.right,arr);
		arr.remove(arr.size()-1);
	
	}
	public static void main(String[] main) {
		Node root=new Node(25);
		root.left=new Node(10);
		root.right=new Node(40);
		root.left.left=new Node(5);
		root.left.right=new Node(20);
		root.right.left=new Node(30);
		root.right.right=new Node(50);
		System.out.println(root.data);
		ArrayList<Integer>arr=new ArrayList<Integer>();
		root_to_leaf(root,arr);
		
	}
}
