class Solution {
    public int maxNumberOfBalloons(String text) {
        String s = "balloon";
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i = 0 ; i < text.length();i++){
            char ch = text.charAt(i);
            map.put(ch , map.getOrDefault(ch,0)+1);
        }
        HashMap<Character,Integer> required  = new HashMap<>();
        for(int i = 0 ; i < s.length();i++){
            char ch = s.charAt(i);
            required.put(ch , required.getOrDefault(ch,0)+1);
        }
        int result = Integer.MAX_VALUE;
        for(char ch : required.keySet()){
            int available = map.getOrDefault(ch,0);
            int need = required.get(ch);
            int possible = available/need;
            result = Math.min(possible,result);
        }
        return result;
    }
}