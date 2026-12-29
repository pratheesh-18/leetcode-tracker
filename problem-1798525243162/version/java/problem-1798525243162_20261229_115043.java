// Last updated: 12/29/2026, 11:50:43 AM
1class Solution {
2    public boolean isOneBitCharacter(int[] bits) {
3         int i = 0;
4
5        while (i < bits.length - 1) {
6
7            if (bits[i] == 1) {
8                i += 2;
9            }
10            else {
11                i++;
12            }
13        }
14
15        return i == bits.length - 1;
16    }
17        
18    }
19