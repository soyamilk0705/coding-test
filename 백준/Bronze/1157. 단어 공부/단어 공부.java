
import java.io.*;
import java.util.*;


public class Main {
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		String str = br.readLine();
		Map<Character, Integer> map = new HashMap<>();
		
		int max = Integer.MIN_VALUE;
		
		if(str.length() == 1) {
			System.out.println(Character.toUpperCase(str.charAt(0)));
			return;
		}
		
		for(char c : str.toCharArray()) {
			c = Character.toUpperCase(c);
			map.put(c, map.getOrDefault(c, 0)+1);
			max = Math.max(max, map.get(c));
		}
		
		String answer = "";
		
		for(Character key : map.keySet()) {
			if(map.get(key) == max) {
				answer += key;
			}
		}
		
		
		if(answer.length() > 1) {
			System.out.println("?");
		} else {
			System.out.println(answer);
		}
		
	
	}
}