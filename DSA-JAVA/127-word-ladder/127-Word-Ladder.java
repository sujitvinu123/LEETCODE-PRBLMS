class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        int d=1;
        Queue<String> pq=new LinkedList<>();
        Set<String> set=new HashSet<>(wordList);
        Set<String> v=new HashSet<>();
        if(!set.contains(endWord))return 0;
        pq.add(beginWord);
        v.add(beginWord);
        while(!pq.isEmpty()){
            int size=pq.size();
            for(int j=0;j<size;j++){
            String s=pq.poll();
            if(s.equals(endWord))return d;
            char[] ar=s.toCharArray();
            for(int i=0;i<ar.length;i++){
                char org=ar[i];
                for(char ch='a';ch<='z';ch++){
                    ar[i]=ch;
                    String newe=new String(ar);
                    if(set.contains(newe) && !v.contains(newe)){
                        pq.add(newe);
                        v.add(newe);
                    }
                   

                }
                ar[i]=org;
            }
                
            }
            d++;
        }
        return 0;
    }
}