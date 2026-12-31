// Last updated: 12/31/2026, 11:24:18 AM
1class Solution {
2    public double calculateTax(int[][] brackets, int income) {
3
4        double tax = 0;
5        int prev = 0;
6
7        for (int[] bracket : brackets) {
8
9            int upper = bracket[0];
10            int percent = bracket[1];
11
12            if (income >= upper) {
13
14                tax += (upper - prev) * percent / 100d;
15                prev = upper;
16
17            } else {
18
19                tax += (income - prev) * percent / 100d;
20                return tax;
21            }
22        }
23
24        return tax;
25    }
26}