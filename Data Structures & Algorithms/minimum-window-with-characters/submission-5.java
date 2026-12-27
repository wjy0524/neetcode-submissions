class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) return "";

        Map<Character, Integer> tFreq = new HashMap<>();
        Map<Character, Integer> windowFreq = new HashMap<>();

        for(int i=0; i<t.length(); i++){
            tFreq.put(t.charAt(i), tFreq.getOrDefault(t.charAt(i), 0) + 1);
        }

        //window의 시작은 string t에 포함한 알파벳을 만났을 때 까지 다 시작점이다
        int need = tFreq.size();
        int have = 0;
        int left = 0;
        int minLen = Integer.MAX_VALUE;
        int start = 0;

        for(int right=0; right<s.length(); right++){
            char curC = s.charAt(right);
            windowFreq.put(curC, windowFreq.getOrDefault(curC, 0) + 1);
            if(tFreq.containsKey(curC) && tFreq.get(curC).equals(windowFreq.get(curC))){
                have++;
            }
            while(have == need){
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    start = left;
                }
                char l = s.charAt(left);
                windowFreq.put(l, windowFreq.get(l)-1);
                if(tFreq.containsKey(l) && tFreq.get(l) > windowFreq.get(l)){
                    have--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(start, start + minLen);
    }
}
