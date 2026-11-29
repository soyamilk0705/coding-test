
import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	
		int m = Integer.parseInt(br.readLine());
		StringTokenizer st;
		
		Set<String> set = new HashSet<>();
		StringBuilder sb = new StringBuilder();
		
		for(int i=0; i<m; i++) {
			st = new StringTokenizer(br.readLine());
			String str = st.nextToken();
			
			if(str.equals("all") || str.equals("empty")) {
				program(str, set);
			} else {
				String x = st.nextToken();
				program(str, x, set, sb);
			}
		}
	
		System.out.println(sb.toString());
	}
	
	public static void program(String str, Set<String> set) {
		if(str.equals("all")) {
			for(int i=1; i<=20; i++) {
				set.add(String.valueOf(i));
			}
		}
		
		if(str.equals("empty")) {
			set.clear();
		} 
	}
	
	public static void program(String str, String x, Set<String> set, StringBuilder sb) {
		if(str.equals("add")) {
			set.add(x);
		} 
		
		if(str.equals("remove")) {
			set.remove(x);
		} 
		
		if(str.equals("check")) {
			if(set.contains(x)) {
				sb.append("1\n");
			} else {
				sb.append("0\n");
			}
		}
		
		if(str.equals("toggle")) {
			if(set.contains(x)) {
				set.remove(x);
			} else {
				set.add(x);
			}
		}
		
	}
	
	
}
