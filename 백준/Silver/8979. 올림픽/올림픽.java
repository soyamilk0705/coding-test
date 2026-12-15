
import java.io.*;
import java.util.*;


public class Main {
	static class Country implements Comparable<Country>{
		int num;
		int gold;
		int silver;
		int blonze;
		
		public Country(int num, int gold, int silver, int blonze) {
			this.num = num;
			this.gold = gold;
			this.silver = silver;
			this.blonze = blonze;
		}
		
		
		@Override
		public int compareTo(Country o) {
			if(this.gold == o.gold) {
				if(this.silver == o.silver) {
					return o.blonze - this.blonze;
				}
				return o.silver - this.silver;
			}
			return o.gold - this.gold;
		}
		
		
	}
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		int N = Integer.parseInt(st.nextToken());
		int K = Integer.parseInt(st.nextToken());
		
		List<Country> countries = new ArrayList<>();
		
		for(int i=0; i<N; i++) {
			st = new StringTokenizer(br.readLine());

			int name = Integer.parseInt(st.nextToken());
			int gold = Integer.parseInt(st.nextToken());
			int silver = Integer.parseInt(st.nextToken());
			int blonze = Integer.parseInt(st.nextToken());
			
			countries.add(new Country(name, gold, silver, blonze));
			
		}
		
		Collections.sort(countries);
		
		if(countries.get(0).num == K) {
			System.out.println(1);
			return;
		}
		
		int score = 1;
		int eqCnt = 0;
		
		for(int i=1; i<N; i++) {
			
			Country c1 = countries.get(i-1);
			Country c2 = countries.get(i);
			
			if(c1.gold == c2.gold && c1.silver == c2.silver && c1.blonze == c2.blonze) {
				eqCnt++;
			} else {
				score += eqCnt + 1;
				eqCnt = 0;
			}
			
			if(c2.num == K) {
				System.out.println(score);
				return;
			}
		}

	}
	
}
