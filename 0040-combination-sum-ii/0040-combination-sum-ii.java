class Solution {

    void fun(int[] candidates,int target,int n,List<List<Integer>> res,List<Integer> temp,int idx,int sum)
    {
        
            if(sum==target)
            {
                res.add(new ArrayList<>(temp));
                return;
            }
            if(idx==n || sum>target)
            {
                return;
            }
        int  next=idx+1;
        while(next<n && candidates[next] == candidates[idx])
         {
               next++;
         }
        fun(candidates,target,n,res,temp,next,sum);
        temp.add(candidates[idx]);
        sum=sum+candidates[idx];
            fun(candidates,target,n,res,temp,idx+1,sum);
            temp.remove(temp.size()-1);
            sum=sum-candidates[idx];
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res= new ArrayList<>();

        List<Integer> temp=new ArrayList<>();

        fun(candidates,target,candidates.length,res,temp,0,0);
        return res;
    }
}