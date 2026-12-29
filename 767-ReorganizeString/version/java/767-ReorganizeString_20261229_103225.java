// Last updated: 12/29/2026, 10:32:25 AM
1class Solution {
2    public String reorganizeString(String s) {
3       HashMap<Character,Integer> map=new HashMap<>();
4       char[] arr=s.toCharArray();
5       for(int i=0;i<arr.length;i++){
6        map.put(arr[i],map.getOrDefault(arr[i],0)+1);
7
8       }
9       PriorityQueue<Character> pq=new PriorityQueue<>(
10        (a,b)-> map.get(b)-map.get(a)
11       );
12       pq.addAll(map.keySet());
13       StringBuilder sb=new StringBuilder();
14
15       while(pq.size()>1){
16        char first =pq.poll();
17        char sec=pq.poll();
18
19        map.put(first, map.get(first) - 1);
20        map.put(sec, map.get(sec) - 1);
21
22        sb.append(first);
23        sb.append(sec);
24
25        if(map.get(first)>0){
26            pq.add(first);
27        }
28        if(map.get(sec)>0){
29            pq.add(sec);
30        }
31       }
32
33        if (!pq.isEmpty()) {
34            char last = pq.poll();
35
36            if (map.get(last) > 1) {
37                return "";
38            }
39
40            sb.append(last);
41        }
42        return sb.toString();
43        
44    }
45}