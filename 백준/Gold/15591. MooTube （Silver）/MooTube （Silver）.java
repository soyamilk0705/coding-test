import java.io.*;
import java.util.*;


public class Main {
	static class Node{
		int num;
		int weight;
		
		public Node(int num, int weight) {
			this.num = num;
			this.weight = weight;
		}
	}
	
	static int N, Q;
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		Q = Integer.parseInt(st.nextToken());
		
		List<Node>[] graph = new ArrayList[N+1];
		
		for(int i=1; i<=N; i++) {
			graph[i] = new ArrayList<>();
		}
		
		for(int i=0; i<N-1; i++) {
			st = new StringTokenizer(br.readLine());
			
			int p = Integer.parseInt(st.nextToken());
			int q = Integer.parseInt(st.nextToken());
			int r = Integer.parseInt(st.nextToken());
			
			graph[p].add(new Node(q, r));
			graph[q].add(new Node(p, r));
		}
		
		
		for(int i=0; i<Q; i++) {
			st = new StringTokenizer(br.readLine());

			int K = Integer.parseInt(st.nextToken());
			int V = Integer.parseInt(st.nextToken());
			
			boolean[] visited = new boolean[N+1];
			Queue<Node> queue = new LinkedList<>();
			
			queue.offer(new Node(V, Integer.MAX_VALUE));
			visited[V] = true;
			
			int count = 0;
			
			while(!queue.isEmpty()) {
				Node current = queue.poll();
				
				for(Node next : graph[current.num]) {
					if(visited[next.num]) {
						continue;
					}
					
					visited[next.num] = true;
					
					int min = Math.min(current.weight, next.weight);
					
					if(min >= K) {
						count++;
						queue.offer(new Node(next.num, min));
					}
				}
			}
			System.out.println(count);
		
		}
	}
	
	
}