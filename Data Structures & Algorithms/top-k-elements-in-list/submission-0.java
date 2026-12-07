class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // Need to create hashmap for freq
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        for (int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        // create bucket
        List<Integer>[] list = new List[nums.length+1];
        for (Map.Entry<Integer,Integer> entry : map.entrySet()){
            int key = entry.getKey();
            int freq = entry.getValue();
            if(list[freq] == null){
                list[freq] = new ArrayList<>();
            }
            list[freq].add(key);
        } 
        // find k freq most element
        int[] result = new int[k];
        int index = 0;
        for (int i=list.length-1;i>=1;i--){
            if (list[i]!=null){
                for (int num:list[i]){
                    result[index++] = num;
                    if(index == k){
                        return result;
                    }
                }
            }
        }
        return result;
    }
}
