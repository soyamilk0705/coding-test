
import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		int[] dist = new int[100001];
		
		Queue<Integer> queue = new LinkedList<>();
		queue.offer(N);
		
		Arrays.fill(dist, -1);
		dist[N] = 0;
		
		while(!queue.isEmpty()) {
			int now = queue.poll();
			
			int[] next = new int[] {now+1, now-1, now*2};
			
			for(int n : next) {
				if(n >= 0 && n < 100001 && dist[n] == -1) {
					dist[n] = dist[now]+1;
					queue.offer(n);
				}
			}
			
		}
		
		System.out.println(dist[K]);
		
	}
	
}