class Solution {
    public int calPoints(String[] operations) {
        int result = 0;
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < operations.length; i++) {
            if (operations[i].equals("+")) {
                int a = s.pop();
                int r = s.peek() + a;
                s.push(a);
                s.push(r);
            } else if (operations[i].equals("C")) {
                s.pop();
            } else if (operations[i].equals("D")) {
                s.push(s.peek() * 2);
            } else {
                s.push(Integer.parseInt(operations[i]));
            }
        }
        while (!s.isEmpty()) {
            result += s.pop();
        }
        return result;
    }
}