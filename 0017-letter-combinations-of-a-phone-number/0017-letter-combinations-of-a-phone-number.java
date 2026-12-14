class Solution {
    HashMap<Character,String> map=new HashMap<>();
    void fun(String digits, List<String> res, StringBuilder temp,int n,int idx)
    {
        if(idx==n)
        {
            res.add(temp.toString());
            return;
        }
        String choice =map.get(digits.charAt(idx));
        for(int i=0;i<choice.length();i++)
        {
            temp.append(choice.charAt(i));
            fun(digits,res,temp,n,idx+1);
            temp.deleteCharAt(temp.length()-1);
        }
        return ;
    }
    public List<String> letterCombinations(String digits) {
        List<String> res=new ArrayList<>();
        if (digits.length() == 0) {
            return res;
        }

        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
        fun( digits ,res,new StringBuilder(),digits.length(),0);
        return res;

    }
}