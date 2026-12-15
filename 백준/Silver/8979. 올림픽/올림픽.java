import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		int[][] countries = new int[N][4];
		
		for(int i=0; i<N; i++) {
			st = new StringTokenizer(br.readLine());
			
			for(int j=0; j<4; j++) {
				countries[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		Arrays.sort(countries, (a, b) -> {
			if(a[1] != b[1]) {
				return Integer.compare(b[1], a[1]);
			}
			if(a[2] != b[2]) {
				return Integer.compare(b[2], a[2]);
			}
			return Integer.compare(b[3], a[3]);
		});
		
		int rank = 1;
		
		for(int i=0; i<N; i++) {
			if(countries[i][0] == K) {
				for(int j=i-1; j>=0; j--) {
					if(countries[i][1] != countries[j][1]
							|| countries[i][2] != countries[j][2]
							|| countries[i][3] != countries[j][3]) {
						rank = j+2;
						break;
					}
				}
				System.out.println(rank);
				break;
			}
		}

	}
	
}
