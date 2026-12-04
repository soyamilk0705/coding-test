
import java.io.*;
import java.util.*;


public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int R = Integer.parseInt(st.nextToken());
		int C = Integer.parseInt(st.nextToken());
		int N = Integer.parseInt(st.nextToken());

		
		int[] dx = {-1, 1, 0, 0};
		int[] dy = {0, 0, -1, 1};
		
		int[][] bomb = new int[R][C];
		
		for(int i=0; i<R; i++) {
			String line = br.readLine();
			
			for(int j=0; j<C; j++) {
				if(line.charAt(j) == 'O') {
					bomb[i][j] = 0;
				} else {
					bomb[i][j] = -1;
				}
			}
		}
		
		
		
		for(int time=1; time<=N; time++) {
			if(time % 2 == 0) {
				for(int i=0; i<R; i++) {
					for(int j=0; j<C; j++) {
						if(bomb[i][j] == -1) {
							bomb[i][j] = time;
						}
					}
				}
			} else {
				boolean[][] isBomb = new boolean[R][C];
				
				for(int i=0; i<R; i++) {
					for(int j=0; j<C; j++) {
						if(time - bomb[i][j] == 3) {
							isBomb[i][j] = true;
							
							for(int k=0; k<4; k++) {
								int nx = dx[k] + i;
								int ny = dy[k] + j;
								
								if(nx >= 0 && nx < R && ny >= 0 && ny < C) {
									isBomb[nx][ny] = true;
								}
							}
						}
					}
					
				}
				
				for(int i=0; i<R; i++) {
					for(int j=0; j<C; j++) {
						if(isBomb[i][j]) {
							bomb[i][j] = -1;
						}
					}
				}
				
			}
			
		}
	
		StringBuilder sb = new StringBuilder();

		for(int i=0; i<R; i++) {
			for(int j=0; j<C; j++) {
				sb.append(bomb[i][j] == -1 ? '.' : 'O');
			}
			sb.append('\n');
		}
		
		System.out.println(sb.toString());
	}
}

