package jungol.Silver.j5390_블록게임;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;

public class jo5390 {

	static int ans[] = new int[26];
	static int alpha[] = new int[26];
	
	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
		
		
		int n = Integer.parseInt(br.readLine());
	
		for(int i = 0; i < n; i++) {
			StringTokenizer st = new StringTokenizer(br.readLine());
			
			String st1 = st.nextToken();
			String st2 = st.nextToken();
			
			int st1Arr[] = new int[26];
			int st2Arr[] = new int[26];
			
			for(int j = 0; j < st1.length(); j++) {
				int c = st1.charAt(j) - 'a';
				
				st1Arr[c]++;
			}
			
			for(int j = 0; j < st2.length(); j++) {
				int c = st2.charAt(j) - 97;
				
				st2Arr[c]++;
			}
			
//			for(int j = 0; j < 26; j++) {
//				if(st1Arr[j] > st2Arr[j]) {
//					alpha[j] = st1Arr[j];
//				}
//				else {
//					alpha[j] = st2Arr[j];
//				}
//			}
//			
//			for(int j = 0; j < 26; j++) {
//				ans[j] += alpha[j];
//			}
			
			for(int j = 0; j < 26; j++) {
				ans[j] += Math.max(st1Arr[j], st2Arr[j]);
			}
			
		}
		
		for(int number : ans) {
			bw.write(number + "\n");
		}
		
		
		
		bw.flush();
		bw.close();
	}

}
