
import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringBuilder sb = new StringBuilder();
		
		int m = Integer.parseInt(br.readLine());
		int set = 0;
		
		for(int i=0; i<m; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			String command = st.nextToken();
			
			switch(command) {
				case "add":{
					int x = Integer.parseInt(st.nextToken());
					set |= (1 << x);
					break;
				}
				
				case "remove": {
					int x = Integer.parseInt(st.nextToken());
					set &= ~(1 << x);
					break;
				}
				
				case "check": {
					int x = Integer.parseInt(st.nextToken());
					sb.append((set & (1 << x)) != 0 ? 1 : 0).append('\n');
					break;
				}
				
				case "toggle":{
					int x = Integer.parseInt(st.nextToken());
					set ^= (1 << x);
					break;
				}
				
				case "all": {
					set = (1 << 21) - 1;
					break;
				}
				
				case "empty": {
					set = 0;
					break;
				}
			}
			
		}
		
		System.out.print(sb);
	}
	
	
}

