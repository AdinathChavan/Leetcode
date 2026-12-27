class Solution {

    class Pair{
        String s;
        int steps;

        Pair(String s, int steps){
            this.s= s;
            this.steps = steps;
        }
    }
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        Set<String> set = new HashSet<>();
        Queue<Pair> que = new LinkedList<>();

        for(int i=0; i<wordList.size(); i++) set.add(wordList.get(i));

        que.add(new Pair(beginWord,1));

        set.remove(beginWord);
        while(!que.isEmpty()){

            Pair p = que.poll();
            if(p.s.equals(endWord)) return p.steps;

            isPossible(p, set, que);

        }


        return 0;
        
    }

    public void isPossible(Pair p, Set<String> set, Queue<Pair> que){

        StringBuffer s = new StringBuffer(p.s);

        for(int i=0; i<s.length(); i++){
            
            for(char c='a'; c<='z'; c++){
                if(c==s.charAt(i)) continue;
                s.setCharAt(i,c);
                if(set.contains(s.toString())){
                    que.add(new Pair(s.toString(),p.steps+1));
                    set.remove(s.toString());
                } 
            }

            s.setCharAt(i,p.s.charAt(i));
        }
    }
}