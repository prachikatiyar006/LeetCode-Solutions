class Solution {
    public String reverseVowels(String s) {
        char[] arr=s.toCharArray();
        int low=0;
        int high=arr.length-1;
        while(low<high){
            while(low<high&&!isVowel(arr[low])){
                low++;
            }
            while(low<high&&!isVowel(arr[high])){
                high--;
            }
            char temp=arr[low];
            arr[low]=arr[high];
            arr[high]=temp;
            low++;
            high--;
        }
        return new String(arr);
    }
    public boolean isVowel(char ch){
        return "aeiouAEIOU".indexOf(ch)!=-1;
    }
}
