
import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		int R = Integer.parseInt(st.nextToken());
		int C = Integer.parseInt(st.nextToken());
		int N = Integer.parseInt(st.nextToken());
		
		String[][] board = new String[R][C];
		int[][] bomb = new int[R][C];
		
		for(int i=0; i<R; i++) {
			String line = br.readLine();
			
			for(int j=0; j<C; j++) {
				board[i][j] = String.valueOf(line.charAt(j));
				if(board[i][j].equals("O")) {
					bomb[i][j] = 0;
				} else {
					bomb[i][j] = -1;
				}
			}
		}
		
		
		int time = 1;
		int min = 0;
		
		int[] dx = {-1, 1, 0, 0};
		int[] dy = {0, 0, -1, 1};
		
		while(time < N) {
			time++;
			
			if(time - min == 3) {
				for(int i=0; i<R; i++) {
					for(int j=0; j<C; j++) {
						if(bomb[i][j] == min) {
							board[i][j] = ".";
							bomb[i][j] = -1;
							for(int k=0; k<4; k++) {
								int nx = i + dx[k];
								int ny = j + dy[k];
							
								if(nx >= 0 && nx < R && ny >= 0 && ny < C && bomb[nx][ny] != min) {
									board[nx][ny] = ".";
									bomb[nx][ny] = -1;
								}
							}
						}
					}
				}
				min+=2;
			} else {
				for(int i=0; i<R; i++) {
					for(int j=0; j<C; j++) {
						if(bomb[i][j] == -1) {
							board[i][j] = "O";
							bomb[i][j] = time;
						}
					}
				}
			}
		}
		
		for(int i=0; i<R; i++) {
			for(int j=0; j<C; j++) {
				System.out.print(board[i][j]);
			}
			System.out.println();
		}
		
	}
	
	
}
