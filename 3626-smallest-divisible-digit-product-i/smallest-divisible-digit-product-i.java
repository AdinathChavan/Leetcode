class Solution {
    public int smallestNumber(int n, int t) {

        boolean check = true;

        while(check){
            
            if(isEqual(n,t)){
                break;
            }
            n++;
        }

        return n;

        
    }

    public boolean isEqual(int n, int t){
        int product = 1;
        while(n!=0){
            int k = n%10;
            product *= k;
            n = n/10;
        }

        if(product%t==0) return true;
        return false;
    }
}