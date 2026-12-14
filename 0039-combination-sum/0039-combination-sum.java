class Solution {
    
    void fun(int[] candidates,int target,int n,List<List<Integer>> res, List<Integer> tmp,int idx,int sum)
    {
        if(idx==n)
        {
            if(sum==target)
            {
                res.add(new ArrayList<>(tmp));
               
            }
            return;
        }

        fun(candidates,target,n,res,tmp,idx+1,sum);

        if(candidates[idx]+sum<=target)
        {
            tmp.add(candidates[idx]);
            sum=sum+candidates[idx];
            fun(candidates,target,n,res,tmp,idx,sum);
            tmp.remove(tmp.size()-1);
            sum=sum-candidates[idx];
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>>  res= new ArrayList<>();

        List<Integer> tmp=new ArrayList<>();

        fun(candidates,target,candidates.length,res,tmp,0,0);

        return res;
    }
}