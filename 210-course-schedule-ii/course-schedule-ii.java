class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        int m = prerequisites.length;

        List<List<Integer>> adj = new ArrayList<>();

        int[] inDegree = new int[numCourses];

        for(int i=0; i<numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] e : prerequisites){
            int c = e[0];
            int p = e[1];
            adj.get(p).add(c);
            inDegree[c]++;
        }

        Queue<Integer> que = new LinkedList<>();

        for(int i=0; i<numCourses; i++){
            if(inDegree[i]==0) que.offer(i);
        }

        int[] order = new int[numCourses];
        int index =0;

        while(!que.isEmpty()){
            int curr = que.poll();
            order[index++]=curr;

            for(int n : adj.get(curr)){
                inDegree[n]--;
                if(inDegree[n]==0) que.offer(n);
            }
        }

        return index == numCourses ? order : new int[0];

    }

}
   