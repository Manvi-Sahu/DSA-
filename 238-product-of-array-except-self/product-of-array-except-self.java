class Solution {
    public int[] productExceptSelf(int[] arr) {
    int n=arr.length;
    int[] res= new int[n];
    int productOfPre=1;
    int productOfPost=1;
 
    for(int i=0;i<n;i++){
        res[i]=productOfPost;
        productOfPost*=arr[i];
    }
    System.out.println(Arrays.toString(arr));
    System.out.println(Arrays.toString(res));
    for(int i=n-1;i>=0;i--){
        res[i]*=productOfPre;
        productOfPre*=arr[i];

    } 
       return res;
  }   
}