class Solution {

    void fun(int[] nums,int n,List<List<Integer>> res,List<Integer> temp,int idx )
    {
        if(idx==n)
        {
            res.add(new ArrayList<>(temp));
            return;
        }
        int next =idx+1;

        while(next<n && nums[next]==nums[idx])
        {
            next++;
        }
        fun(nums,n,res,temp,next);

        temp.add(nums[idx]);

        fun(nums,n,res,temp,idx+1);

        temp.remove(temp.size()-1);
        
    }
    public List<List<Integer>> subsetsWithDup(int[] nums) 
    {
        Arrays.sort(nums);
        List<Integer> temp = new ArrayList<>();

        List<List<Integer>> res = new ArrayList<>();

        fun(nums,nums.length,res,temp,0);

        return res;
    }
}