import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		int[] dist = new int[100001];
		Arrays.fill(dist, -1);
		
		Queue<Integer> queue = new LinkedList<>();
		
		queue.offer(N);
		dist[N] = 0;
		
		while(!queue.isEmpty()) {
			int now = queue.poll();
			
			if(now == K) {
				System.out.println(dist[now]);
				return;
			}
			
			int[] next = {now-1, now+1, now*2};
			
			for(int n : next) {
				if(n < 0 || n > 100000 || dist[n] != -1) {
					continue;
				}
				
				dist[n] = dist[now] + 1;
				queue.offer(n);
			}
			
		}
		
	}
	
}