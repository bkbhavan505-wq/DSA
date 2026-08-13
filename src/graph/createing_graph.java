package graph;

import java.util.ArrayList;

public class createing_graph {

	public static void main(String[] args) {
		
		ArrayList<ArrayList<Integer>> graph=new ArrayList<ArrayList<Integer>>();
		
		for(int i=0;i<5;i++) {
			graph.add(new ArrayList<Integer>());
		}
		graph.get(0).add(1);
		graph.get(0).add(2);
		graph.get(1).add(0);
		graph.get(1).add(2);
		graph.get(1).add(3);
		graph.get(2).add(0);
		graph.get(2).add(1);
		graph.get(2).add(3);
		graph.get(3).add(1);
		graph.get(3).add(2);
		
		
		for(int i=0;i<graph.size();i++) {
			System.out.println(i+"--->"+graph.get(i));
		}
	}
}
