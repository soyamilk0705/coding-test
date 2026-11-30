
import java.io.*;
import java.util.*;


public class Main {
	static class Node{
		int e;
		int w;
		
		public Node(int e, int w) {
			this.e = e;
			this.w = w;
		}
	}
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int Q = Integer.parseInt(st.nextToken());
		
		List<Node>[] nodes = new ArrayList[N+1];
		
		for(int i=1; i<=N; i++) {
			nodes[i] = new ArrayList<>();
		}
		
		for(int i=0; i<N-1; i++) {
			st = new StringTokenizer(br.readLine());
			
			int p = Integer.parseInt(st.nextToken());
			int q = Integer.parseInt(st.nextToken());
			int r = Integer.parseInt(st.nextToken());
			
			nodes[p].add(new Node(q, r));
			nodes[q].add(new Node(p, r));
		}
		
		for(int i=0; i<Q; i++) {
			st = new StringTokenizer(br.readLine());
			int k = Integer.parseInt(st.nextToken());
			int v = Integer.parseInt(st.nextToken());
			
			boolean[] visited = new boolean[N+1];
			Queue<Node> queue = new LinkedList<>();
			queue.offer(new Node(v, Integer.MAX_VALUE));
			visited[v] = true;
			
			int cnt = 0;
			
			while(!queue.isEmpty()) {
				Node cur = queue.poll();
				
				for(Node next : nodes[cur.e]) {
					if(visited[next.e]) {
						continue;
					}

					int min = Math.min(cur.w, next.w);
					
					if(k <= min) {
						cnt++;
						queue.offer(new Node(next.e, min));
						visited[next.e] = true;
					}
					
				}
				
			}
			
			System.out.println(cnt);
		}
		
	}
	
	
}

