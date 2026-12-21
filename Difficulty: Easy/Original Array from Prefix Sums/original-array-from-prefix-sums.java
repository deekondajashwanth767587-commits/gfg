class Solution {
    public ArrayList<Integer> decodeArray(int[] presum) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        result.add(presum[0]);
        for(int i=1;i<presum.length;i++){
            int n = presum[i]-presum[i-1];
            result.add(n);            
        }
        return result;
        
    }
}