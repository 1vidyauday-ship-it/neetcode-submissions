class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Pair<Integer, Integer>> stack = new Stack<>();
        stack.add(new Pair<>(temperatures[0], 0));
        int j = 0;
        int[] ans = new int[temperatures.length];

        for (int i = 1; i < temperatures.length;  i++) {
            while (!stack.isEmpty() && stack.peek().getKey() < temperatures[i]) {
                int k = stack.peek().getValue();
                ans[k] = i - k;
                stack.pop();
            }
            stack.add(new Pair<>(temperatures[i], i));
        }
       
        return ans;
    }
}
