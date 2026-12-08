

import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		int P = Integer.parseInt(br.readLine());
		
		StringBuilder sb = new StringBuilder();
		StringTokenizer st;
		
		for(int i=0; i<P; i++) {
			st = new StringTokenizer(br.readLine());
			
			int num = Integer.parseInt(st.nextToken());
			

			int[] heights = new int[20];
			
			for(int j=0; j<20; j++) {
				heights[j] = Integer.parseInt(st.nextToken());
			}
			
			int cnt = play(heights);
			
			sb.append(num).append(" ").append(cnt).append("\n");
			
		}
		
		System.out.println(sb.toString());
		
	}
	
	static int play(int[] heights) {
		int cnt = 0;
		
		for(int i=1; i<20; i++) {
			int current = heights[i];
			int j = i-1;
			
			while(j >= 0 && heights[j] > current) {
				heights[j+1] = heights[j];
				cnt++;
				j--;
			}
			
			heights[j+1] = current;
		}
		
		return cnt;
		
	}
}


