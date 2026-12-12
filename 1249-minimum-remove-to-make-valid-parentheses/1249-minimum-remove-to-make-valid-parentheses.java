class Solution {
    public String minRemoveToMakeValid(String s) {
        StringBuilder sb = new StringBuilder();
        int open = 0 ;
        for (char ch : s.toCharArray()){
            if(ch == '('){
                open++;
            }else if(ch == ')'){
                if(open == 0){
                    continue ;
                }
                open--;
            }
            sb.append(ch);
        }
        StringBuilder res = new StringBuilder();
   
        for ( int i = sb.length()-1 ; i >= 0; i--){
            char ch = sb.charAt(i);
            if(ch == '(' && open > 0){
                open--;
                continue ;
            }
            res.append(ch);
        }
        return res.reverse().toString();
    }
}