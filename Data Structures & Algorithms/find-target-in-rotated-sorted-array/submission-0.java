class Solution {
    public int search(int[] nums, int target) {
        
        // 1. Initialize pointers
int left=0;
int right=nums.length-1;

        // 2. Start while loop
while(left<=right){


        // 3. Calculate mid
int mid=left+(right-left)/2;
if(nums[mid]==target)
{
    return mid;
}
if(nums[left]<=nums[mid])
{
    if(target>=nums[left]&& target<nums[mid])
    {
        right=mid-1;
    }
    else{
        left=mid+1;
    }
}
else{
    if(target>nums[mid]&&target<=nums[right])
    {
        left=mid+1;
    }
    else{
        right=mid-1;
    }
}
}
     return -1;   // 4. Check if target is found

        // 5. If left half is sorted
            // Check target range
            // Update pointers

        // 6. Otherwise, right half is sorted
            // Check target range
            // Update pointers

        // 7. Target not found
    }
}
