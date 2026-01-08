package org.java.twoPointer;

import java.util.HashSet;

public class RemDupSortArray 
{
	public static void main(String[] args)
	{
		int [] arr = {0,0,1,1,1,2,2,3,3,4};
		// 			  0,1,2,3,4,_,_,_,_,_
		int value = removeDuplicates(arr);
		System.out.println(value);
	}
	static int removeDuplicates(int[] nums)
	{
		int j=0;
		for(int i = 0; i<nums.length;++i)
		{
			if(nums[i]!=nums[j])
			{
				nums[j+1]=nums[i];
				j++;
			}
		}
		return j+1;
	}
}