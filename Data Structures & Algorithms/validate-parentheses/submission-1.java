class Solution {
    public boolean isValid(String s) {
        Stack<Character> stack = new Stack<>();

        for(Character c: s.toCharArray()){
            if(c.equals('{')){
                stack.add('}');
            } else if(c.equals('(')){
                stack.add(')');
            } else if(c.equals('[')){
                stack.add(']');
            } else{
                if(stack.isEmpty() || stack.pop()!=c){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}
