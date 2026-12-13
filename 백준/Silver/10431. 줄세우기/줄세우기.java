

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
			int[] height = new int[20];
			
			int num = Integer.parseInt(st.nextToken());
			
			for(int j=0; j<20; j++) {
				height[j] = Integer.parseInt(st.nextToken());
			}
			
			int cnt = play(height);
			
			sb.append(num).append(" ").append(cnt).append("\n");
			
		}
		
		System.out.println(sb.toString());
		
	}
	
	static int play(int[] height) {
		int cnt = 0;
		
		for(int i=1; i<20; i++) {
			int current = height[i];
			int j = i-1;
			
			while(j >= 0 && height[j] > current) {
				height[j+1] = height[j];
				j--;
				cnt++;
			}
			
			height[j+1] = current;
		}
		
		return cnt;
	}
	
}


