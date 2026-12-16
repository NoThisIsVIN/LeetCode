class Solution {
    public String reverseWords(String s) {
        

        char[] arr = s.toCharArray();

        int left = 0;
        int right =0;
        for(int i =0; i<s.length(); i++){
            
            if(arr[i] == ' '){
                right = i -1;

                while(right > left){
                    char temp = 0;
                    temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;
                    right--;
                    left++;
                }

                left =  i +1;
            }

        }
        right = s.length()-1;

            while(right> left){
                char temp = 0;
                    temp = arr[left];
                    arr[left] = arr[right];
                    arr[right] = temp;
                    right--;
                    left++;
            }
            
    return String.valueOf(arr);}
}