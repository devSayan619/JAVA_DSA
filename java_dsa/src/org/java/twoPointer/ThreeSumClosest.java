package org.java.twoPointer;

import java.util.Arrays;

public class ThreeSumClosest 
{
	public static void main(String[] args)
	{
		// [-1,2,1,-4]
		// -8, -6, -5, -3
		
		//10,20,30,40,50,60,70,80,90
		// [0,1,2]
		// 2,5,6,7 target = 16
		int[] arr = {0,1,2};
		int target = 3;
		int ans = threeSumClosest(arr, target);
		System.out.println(ans);
	}
	/*
	 * When difference between the sum of all number differnce between target is smallest 
	 * we can return the smallest difference
	 * target-sum
	 * */
	public static int threeSumClosest(int[]nums,int target)
	{
		int n = nums.length-1;
		int prevDiff =Integer.MAX_VALUE;
		int ans =0;
		Arrays.sort(nums);
		for(int i = 0; i<n;++i )
		{
			int left = i+1;
			int right = n;
			if(i>0 && nums[i]==nums[i-1])
			{
				continue;
			}
			else
			{
				while(left<right)
				{
					int sum = nums[i]+nums[left]+nums[right];
					int diff = Math.abs(target -sum);
					
					if(diff<prevDiff)
					{
						ans=sum;
						prevDiff=diff;
					}
					if(sum>target)
					{
						right--;
					}
					else if(sum<target)
					{
						left++;
					}
					else
					{
						return sum;
					}
				}
			}

		}
		return ans;
	}
}