class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        
        for (String num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        

        for (int i = 0; i < arr.length; i++) {

            int freq = map.get(arr[i]);

            if (freq == 1)
                k--;
            if (k == 0)
                return arr[i];
        }
        return "";

    }
}
