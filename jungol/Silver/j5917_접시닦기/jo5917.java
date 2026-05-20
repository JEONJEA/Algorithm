package jungol.Silver.j5917_접시닦기;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.Stack;
import java.util.StringTokenizer;

public class jo5917 {

	public static void main(String[] args) throws Exception {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));

		Stack<Integer> stack = new Stack<>();
		
		StringTokenizer st = new StringTokenizer(br.readLine());
		int n = Integer.parseInt(st.nextToken());
		int t = Integer.parseInt(st.nextToken());
		
		int sIndex = 1; // 스택 삽입 데이터
		int[] sArr = new int[n]; // 출력 배열
		int aIndex = n - 1; // 출력 배열 인덱스
		
		for(int i = 0; i < t; i++) {
			st = new StringTokenizer(br.readLine());
			int c = Integer.parseInt(st.nextToken());
			int d = Integer.parseInt(st.nextToken());
			
			if(c == 1) {
				for(int j = 0; j < d; j++) {
					stack.push(sIndex);
					sIndex++;
				}
			}
			else if(c == 2) {
				for(int k = 0; k < d; k++) {
					sArr[aIndex] = stack.pop();
					aIndex--;
				}
			}
		}
		
		for(int i = 0; i < n; i++) {
			bw.write(sArr[i] + "\n");
		}
		
		bw.flush();
		bw.close();
	}

}
