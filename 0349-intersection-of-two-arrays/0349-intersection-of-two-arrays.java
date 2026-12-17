class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> ans= new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int x:nums1){
            set.add(x);
        }
        for(int x:nums2){
            if(set.contains(x)){
                ans.add(x);
                set.remove(x);
            }
        }
        int finans[]= new  int [ans.size()];
        for(int i =0;i<ans.size();i++){
            finans[i]=ans.get(i);
        }
        return finans;
    }
}