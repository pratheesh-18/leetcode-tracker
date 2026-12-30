// Last updated: 12/30/2026, 9:28:57 AM
1class Solution {
2    public static int gcd(int a,int b){
3        while(b!=0){
4            int temp=b;
5            b=a%b;
6            a=temp;
7        }
8        return a;
9    }
10    public int countBeautifulPairs(int[] nums) {
11        int count=0;
12        for(int i=0;i<nums.length;i++){
13            for(int j=i+1;j<nums.length;j++){
14                String a=Integer.toString(nums[i]);
15                int first=a.charAt(0)-'0';
16                String b=Integer.toString(nums[j]);
17                int last =b.charAt(b.length()-1)-'0';
18                int gcd=gcd(first,last);
19                if(gcd==1) count++;
20            }
21        }
22        return count;
23        
24    }
25}