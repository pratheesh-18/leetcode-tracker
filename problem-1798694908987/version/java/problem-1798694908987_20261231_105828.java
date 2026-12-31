// Last updated: 12/31/2026, 10:58:28 AM
1class Solution {
2    public int minQueenMoves(int[] source, int[] target) {
3        boolean sameX = source[0] == target[0];
4        boolean sameY = source[1] == target[1];
5
6        if(sameX && sameY) return 0;
7        if(sameX || sameY) return 1;
8        if(Math.abs(source[0] - target[0]) == Math.abs(source[1] - target[1])) return 1;
9        return 2;
10    }
11}