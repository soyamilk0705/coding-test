
import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int N = Integer.parseInt(br.readLine());
		
		int cnt = 1;
		int max = 1;
		
		while(max < N) {
			max += 6*cnt;
			cnt++;
		}
		
		System.out.println(cnt);
		
	}
	
	
}

