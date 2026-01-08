package org.java.twoPointer;

public class RemoveDup_ii 
{
	public static void main(String[] args)
	{
		int arr[] = {1,1,1,2,2,3};
		int arr2[] = {0,0,1,1,1,1,2,3,3};
		int ans = removeDuplicates(arr);
		int ans2 = removeDuplicates(arr2);
		System.out.println(ans);
		System.out.println(ans2);
	}

	static int removeDuplicates(int[] nums)
	{
		int j = 0;
		for(int i =0; i<nums.length;++i)
		{
			if(j<2 || nums[i]!=nums[j-2])
			{
				nums[j++]= nums[i];
			}
		}
		return j;
	}
}