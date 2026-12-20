class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> tempStack = new ArrayDeque<>();
        int[] ansArr = new int[temperatures.length];

        for (int i = 0; i < temperatures.length; i++) {
            if (tempStack.isEmpty()) {
                tempStack.push(i);
            } else {
                while (!tempStack.isEmpty() && temperatures[tempStack.peek()] < temperatures[i]) {
                    ansArr[tempStack.peek()] = i - tempStack.peek();
                    tempStack.pop();
                }
                tempStack.push(i);
            }
        }

        return ansArr;
    }
}
