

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
		
		for(int time = 2; time <= N; time++) {
			if(time % 2 == 0) {
				for(int i=0; i<R; i++) {
					for(int j=0; j<C; j++) {
						if(bomb[i][j] == -1) {
							bomb[i][j] = time;
						}
					}
				}
			} else {
				boolean[][] remove = new boolean[R][C];
				
				for(int i=0; i<R; i++) {
					for(int j=0; j<C; j++) {
						if(bomb[i][j] == time - 3) {
							remove[i][j] = true;
							
							for(int k=0; k<4; k++) {
								int nx = i + dx[k];
								int ny = j + dy[k];
								
								if(nx >= 0 && nx < R && ny >= 0 && ny < C) {
									remove[nx][ny] = true;
								}
							}
						}
					}
				}
				
				
				for (int i = 0; i<R; i++) {
		            for (int j = 0; j<C; j++) {
		                if (remove[i][j]) {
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
		
		System.out.print(sb.toString());
	}
	
	
}


