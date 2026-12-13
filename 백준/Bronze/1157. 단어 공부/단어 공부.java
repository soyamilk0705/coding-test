import java.io.*;
import java.util.*;


public class Main {
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String str = br.readLine().toUpperCase();
		
		int[] arr = new int[26];
		int max = Integer.MIN_VALUE;
		
		
		for(char c : str.toCharArray()) {
			arr[c - 'A']++;
			max = Math.max(arr[c-'A'], max);
		}
		
		boolean found = false;
		char answer = '?';
		
		for(int i=0; i<26; i++) {
			if(arr[i] == max) {
				if(found) {
					System.out.println("?");
					return;
				} else {
					found = true;
					answer = (char) (i + 'A');
				}
				
			}
		}
		
		System.out.println(answer);
		
		
	}
	
	
}
