class Solution {
    public int evalRPN(String[] tokens) {
        Stack<Integer> s = new Stack<>();

        for(int i=0 ; i<tokens.length; i++){
            if(tokens[i].equals("+") || tokens[i].equals("*")|| 
               tokens[i].equals("-") || tokens[i].equals("/") ){

                int second = Integer.valueOf(s.pop());
                int first = Integer.valueOf(s.pop());
                int value = 0;

                if(tokens[i].equals("+")){
                    value = first + second;
                }
                else if(tokens[i].equals("-")){
                    value = first - second;
                }
                else if(tokens[i].equals("*")){
                    value = first * second;
                }
                else if(tokens[i].equals("/")){
                    value = first / second;
                }
                 s.push(value);
                
                
            }
            else {
                s.push(Integer.valueOf(tokens[i]));
            }
        }

        return s.pop();
    }
}