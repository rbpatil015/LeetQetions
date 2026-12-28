class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer>li=new ArrayList<>();
        if(p.length()>s.length()){
            return li;
        }   

        Map<Character,Integer>sm=new LinkedHashMap<>();
        Map<Character,Integer>pm=new LinkedHashMap<>();

       for(int i=0; i<p.length(); i++){
            sm.put(s.charAt(i),sm.getOrDefault(s.charAt(i),0)+1);
            pm.put(p.charAt(i),pm.getOrDefault(p.charAt(i),0)+1);
        }

        if(sm.equals(pm)){
            li.add(0);
        }
            int k=p.length();
        for(int i=k; i<s.length(); i++){
                char ch=s.charAt(i);
                sm.put(ch,sm.getOrDefault(ch,0)+1);

                char remove=s.charAt(i-k);
                sm.put(remove,sm.get(remove)-1);
                if(sm.get(remove)==0){
                    sm.remove(remove);
                }

                if(sm.equals(pm)){
                    li.add(i-k+1);
                }
        }
    return li;
    }
}