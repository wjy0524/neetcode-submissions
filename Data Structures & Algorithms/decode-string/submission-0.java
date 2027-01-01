class Solution {
    public String decodeString(String s) {
        Deque<Integer> countStack = new ArrayDeque<>();  //반복횟수
        Deque<StringBuilder> strStack = new ArrayDeque<>();

        int num = 0;
        StringBuilder sb = new StringBuilder();
        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                num = num * 10 + (c - '0');
            }
            //open bracket을 처음 만나면
            if(c == '['){
                countStack.push(num);
                strStack.push(sb);
                num = 0;
                sb = new StringBuilder();
            }else if(Character.isLetter(c)){
                sb.append(c);
            }else if(c == ']'){
                int repeated = countStack.pop();
                StringBuilder prev = strStack.pop();
                for(int i=0; i<repeated; i++){
                    prev.append(sb);
                }
                sb = prev;
            }
        }

        return sb.toString();
    }
}