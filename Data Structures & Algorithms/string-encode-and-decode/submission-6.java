class Solution {

    public String encode(List<String> strs) {
        //set delimiter # between length of string and actual String
        //num#String
        //I have to make them all into one string so I will use StringBuilder
        StringBuilder sb = new StringBuilder();
        
        //now iterate through each String
        for(String str : strs){
            int len = str.length();
            sb.append(len).append("#").append(str);
        }

        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> result = new ArrayList<>();
        int i = 0;
        while(i < str.length()){
            int delimitIdx = str.indexOf("#", i);
            int len = Integer.parseInt(str.substring(i, delimitIdx));
            int startIdx = delimitIdx + 1;
            result.add(str.substring(startIdx, startIdx + len));
            i = startIdx + len; 
        }

        return result;
    }
}
