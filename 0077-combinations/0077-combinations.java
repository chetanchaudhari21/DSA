class Solution {

    void  fun(int n,int k,List<List<Integer>> res,List<Integer> temp,int idx,int start)
    {
        if(idx==k)
        {
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i=start;i<=n;i++)
        {
            temp.add(i);
            fun(n,k,res,temp,idx+1,i+1);
            temp.remove(temp.size()-1);
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> res=new ArrayList<>();
        List<Integer> temp= new ArrayList<>();

        fun(n,k,res,temp,0,1);

        return res;
    }
}