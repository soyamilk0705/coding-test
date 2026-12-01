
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
			
			Integer[] arr = {a, b, c};
			Arrays.sort(arr);
			
			if(arr[2] >= arr[0] + arr[1]) {
					sb.append("Invalid\n");
			} else if(a == b && b == c) {
				sb.append("Equilateral\n");
			} else if(a == b || b == c || a == c) {
				sb.append("Isosceles\n");
			} else if(a != b && b != c && a != c) {
				sb.append("Scalene\n");
			}
		}
		
		System.out.println(sb.toString());
	}
	
	
}
