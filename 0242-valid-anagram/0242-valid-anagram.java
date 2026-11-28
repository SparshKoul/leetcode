class Solution {
    public boolean isAnagram(String s, String t) {
        int n =s.length();
        int m =t.length();

        if(n != m){
            return false;
        }
        HashMap<Character,Integer> map = new HashMap<>();

        for(int i=0;i<n;i++){
            char ch =s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }


        //nnow we remove from map

        for(int i=0;i<m;i++){
            char ch =t.charAt(i);
            if( !map.containsKey(ch)){
                return false;
            }
            else{
                if(map.get(ch) >1){
                    map.put(ch,map.getOrDefault(ch,0)-1);

                }else{
                    map.remove(ch);
                }
            }
        }
        return map.isEmpty();
        
    }
}