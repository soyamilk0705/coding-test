import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		Queue<int[]> queue = new LinkedList<>();
		boolean[] visited = new boolean[100001];
		
		queue.offer(new int[] {0, N});
		visited[N] = true;
		
		while(!queue.isEmpty()) {
			int[] now = queue.poll();
			
			if(now[1] == K) {
				System.out.println(now[0]);
				return;
			}
			
			int n1 = now[1] + 1;
			int n2 = now[1] - 1;
			int n3 = now[1] * 2;
			
			if(n1 >= 0 && n1 < 100001 && !visited[n1]) {
				queue.offer(new int[] {now[0]+1, n1});
				visited[n1] = true;
			}

			if(n2 >= 0 && n2 < 100001 && !visited[n2]) {
				queue.offer(new int[] {now[0]+1, n2});
				visited[n2] = true;
			}

			if(n3 >= 0 && n3 < 100001 && !visited[n3]) {
				queue.offer(new int[] {now[0]+1, n3});
				visited[n3] = true;
			}
			
		}
		
	}
	
}