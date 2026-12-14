class Solution {

    void  fun(int[] nums,int n, int idx,List<List<Integer>> res,List<Integer> temp)
    {
        if(idx==n)
        {
            res.add(new ArrayList<>(temp));
            return;
        }
        fun(nums,n,idx+1,res,temp);
        temp.add(nums[idx]);
        fun(nums,n,idx+1,res,temp);
        temp.remove(temp.size()-1);
    
    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp=new ArrayList<>();
        fun(nums,nums.length,0,res,temp);
        return res;
    }
}