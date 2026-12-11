class Solution {
    public void duplicateZeros(int[] arr) {
        int n=arr.length;
        List<Integer> h=new ArrayList<>();
        for(int i=0;i<n;i++){
            h.add(arr[i]);
            if(arr[i]==0){
                h.add(0);
            }
        }
        for(int i=0;i<n;i++){
            arr[i]=h.get(i);
        }
        
    }
}