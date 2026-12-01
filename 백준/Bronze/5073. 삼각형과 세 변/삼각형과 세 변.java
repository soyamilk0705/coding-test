
import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		
		while(true) {
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken());
			int b = Integer.parseInt(st.nextToken());
			int c = Integer.parseInt(st.nextToken());
			
			
			if(a == 0 && b == 0 && c == 0) {
				break;
			}
			
			int max = Math.max(a, Math.max(b, c));
			
			if(max >= a + b + c - max) {
				sb.append("Invalid\n");
			} else if(a == b && b == c) {
				sb.append("Equilateral\n");
			} else if(a == b || b == c || a == c) {
				sb.append("Isosceles\n");
			} else {
				sb.append("Scalene\n");
			}
		}
		
		System.out.println(sb.toString());
	}
	
	
}

