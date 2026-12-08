class Solution {
    public int longestConsecutive(int[] nums) {
           // first add element in set
        // check for the longestConsecutive squence in set 
        // essence of this qn: isme ye hai ki kha se suru kre mean kha se count suru kre for squence counting, 1st element jha se hume counting suru krna iske liye hum check krege jis elem ka prev koi element exist nhi krta usoe krege
        if(nums.length==0)return 0;
        int longest =1;
        int count =1;
        HashSet<Integer> ajoba= new HashSet<>();

        for(int num:nums){
            ajoba.add(num);
        }
        // simply check krne ke liye check krege jiska pichla element nhi hoga woh 1st element hoga 
        for(int no:ajoba){
            count=1;
            int x=no;
            if(!ajoba.contains(x-1)){
                while(ajoba.contains(x+1)){
                    x=x+1;
                    count=count+1;
                }
            }
            longest=Math.max(longest,count);
        }
        return longest;
    }
}