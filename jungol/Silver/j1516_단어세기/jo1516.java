package jungol.Silver.j1516_단어세기;

import java.io.*;
import java.util.*;

public class jo1516 {
	public static void main(String[] args) throws IOException  {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
		
//		String str = br.readLine();
//		String[] ss = str.split(" ");
//		for(String s : ss) {
//			bw.write(s + "/");
//		}
//		bw.write(ss.length + "");
		
		
		while(true) {
			// TreeMap은 자동으로 알파벳 순으로 정렬
			Map<String, Integer> map = new TreeMap<String, Integer>();
			String str = br.readLine();
			
			// END가 입력되면 종료
			if(str.equals("END")) break;
			
			// 배열에 단어 담기
//			String[] strArr = str.split(" ");
			
			// StringTokenizer로 빈칸 제거
			StringTokenizer st = new StringTokenizer(str);
			while(st.hasMoreTokens()) {
				String word = st.nextToken();
				// key의 value 개수 추가
				map.put(word, map.getOrDefault(word, 0) + 1);
			}
			
//			// key의 value 개수 추가
//			for(int i = 0; i < strArr.length; i++) {
//				map.put(strArr[i], map.getOrDefault(strArr[i], 0) + 1);
//			}
			
//			// map 정렬
//			List<String> keyList = new ArrayList<>(map.keySet());
//			Collections.sort(keyList);
//			
			// 출력
			for(String key : map.keySet()) {
				bw.write(key + " : " + map.get(key) + "\n");
			}
		}
		
		bw.flush();
		bw.close();
	}
}
