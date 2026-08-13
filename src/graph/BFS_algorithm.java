package graph;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
public class BFS_algorithm {

	public static void bfs(ArrayList<ArrayList<Integer>> graph,int start) {
		
		
		Queue<Integer> queue=new LinkedList<Integer>();
		queue.add(start);
		boolean visited[]=new boolean[graph.size()];
		
		visited[start]=true;
		
		while(!queue.isEmpty()) {
			
			int current=queue.poll();
			
			System.out.println(current);
			
			for(int neighbour:graph.get(current)) {
			if(!visited[neighbour]) {
				visited[neighbour]=true;
				queue.add(neighbour);
			}
		}
			

		}
	
			
	}
	
	
		public static void main(String[] args) {
			
			ArrayList<ArrayList<Integer>> graph=new ArrayList<ArrayList<Integer>>();
			
			for(int i=0;i<6;i++) {
				graph.add(new ArrayList<Integer>());
			}
			graph.get(0).add(1);
			graph.get(0).add(2)
			;
			graph.get(1).add(0);
			graph.get(1).add(3);
			graph.get(1).add(4);
			
			graph.get(2).add(0);
			graph.get(2).add(5);
			
			graph.get(3).add(1);
			
			graph.get(4).add(1);
			
			graph.get(5).add(2);
			
			
			for(int i=0;i<graph.size();i++) {
				System.out.println(i+"--->"+graph.get(i));
			}
			
			bfs(graph, 0);
		}
		
		

}
