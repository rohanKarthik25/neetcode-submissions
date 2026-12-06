class Solution {
    public int evalRPN(String[] tokens) {
        int n = tokens.length;
        Stack<Integer> stack = new Stack<>();
        for(String ch:tokens){
            int total,n1,n2;
            if(ch.equals("+")){
                n2 = stack.pop();
                n1 = stack.pop();
                total = n1+n2;
                stack.push(total);
            }
            else if(ch.equals("-")){
                n2 = stack.pop();
                n1 = stack.pop();
                total = n1-n2;
                stack.push(total);
            }
            else if(ch.equals("*")){
                n2 = stack.pop();
                n1 = stack.pop();
                total = n1*n2;
                stack.push(total);
            }
            else if(ch.equals("/")){
                n2 = stack.pop();
                n1 = stack.pop();
                total = n1/n2;
                stack.push(total);
            }
            else{
                stack.push(Integer.parseInt(ch));
            }
        }
        return stack.peek();
    }
}
