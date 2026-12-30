// Last updated: 12/30/2026, 9:09:49 AM
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        HashMap<String ,Integer> map=new HashMap<>();
4        for(String s:arr){
5            map.put(s,map.getOrDefault(s,0)+1);
6        }
7        for(String s:arr){
8            if(map.get(s)==1){
9                k--;
10                if(k==0){
11                    return s;
12                }
13            }
14        }
15        return "";
16        
17    }
18}