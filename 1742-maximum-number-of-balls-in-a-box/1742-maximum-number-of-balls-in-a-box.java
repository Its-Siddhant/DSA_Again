class Solution {
    public int countBalls(int lowLimit, int highLimit) {
        HashMap<Integer, Integer> x = new HashMap<>();
        int mx = 0;
        for (int i = lowLimit; i <= highLimit; i++) {
            int a = 0, t = i;
            while (t != 0) {
                a += t % 10;
                t /= 10;
            }
            x.put(a, x.getOrDefault(a, 0) + 1);
            mx = Math.max(mx, x.get(a));
        }
        return mx;
    }
}