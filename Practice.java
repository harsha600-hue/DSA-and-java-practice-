
public class Practice {
    public static void main(String []args){
        // object creation
        Solution sn= new Solution();

        //initializing data
        int nums[]= {8,9,2,3,6,7,4,5};

        //call methods
        //sn.CountEvenNumber(nums);   
        //sn.Highest(nums);
        //sn.Reverse(nums);
        sn.OddSum(nums);
    }}


 class Solution{
//Given an integer array nums, count and return the total number of even elements present in the array.
public void CountEvenNumber(int[] nums){
    int count=0;
    for(int i=0; i<nums.length; i++){
        if(nums[i]%2==0){
            count+=1;
        }
    }
    System.out.println("the number of even numbers is "+count);
}

//Given an integer array nums, find and return the largest element present in the array.
public void Highest(int[] nums){
    int max=0;
    for(int i=0; i<nums.length; i++){
        if(nums[i]>max){
            max=nums[i];
        }
       
    }  System.out.println("the highest of all numbers is "+max);
}

//Given an integer array nums, return the elements in reverse order.
public void Reverse(int[] nums){
    for(int i=nums.length-1; i<nums.length; i--){
        System.out.println(nums[i]);
    }
    // alternate methods to return the array reversed is to either use an arraylist or use a temp array 
}

//Given an integer array nums, calculate and return the sum of all odd numbers. If there are no odd numbers, return 0.
public void OddSum(int[] nums){
    int sum=0;
    for(int i=0; i<nums.length; i++){
        if(nums[i]%2!=0){
            sum=sum+nums[i];
        }
    } System.out.println("the sum of odd numbers is "+sum);
}

}






