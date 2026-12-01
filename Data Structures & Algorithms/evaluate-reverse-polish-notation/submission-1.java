class Solution {
    public int evalRPN(String[] tokens) {
        int res = 0;
        Stack<String> stack = new Stack<>(); 

        for (int i = 0; i < tokens.length; i++) {
            if (tokens[i].equals("*") || tokens[i].equals("+") ||
                tokens[i].equals("-") ||tokens[i].equals("/")) {
                    String ys = stack.pop();
                    String xs = stack.pop();
                    int x =  Integer.parseInt(xs);
                    int y =  Integer.parseInt(ys);
                    int ans;
                    if (tokens[i].equals("*")) {
                        ans = x*y;
                    }
                    else if (tokens[i].equals("/")) {
                        ans = x/y;
                    }
                    else if (tokens[i].equals("+")) {
                        ans = x+y;
                    }
                    else  {
                        ans = x-y;
                    }
                    stack.push(ans + "");

                }
            else {
                stack.push(tokens[i]);
            }
            
        }
        return Integer.parseInt(stack.pop());
    }
}
