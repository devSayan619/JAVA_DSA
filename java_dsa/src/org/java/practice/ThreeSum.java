package org.java.practice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class ThreeSum 
{
	public static void main(String[] args)
	{
		// -1,0,1,2,-1,-4 ---- 0,1,1
		int arr[] = { -1, 0, 1, 2, -1, -4 };

		// -4,-1,-1,0,1,2
		// List<List<Integer>> ans = bruteForce(arr);

		List<List<Integer>> ans = twoPointer(arr);

		System.out.println(ans);
	}

	static List<List<Integer>> twoPointer(int[] nums)
	{
		List<List<Integer>> ans = new ArrayList<List<Integer>>();
		Arrays.sort(nums);
		int n = nums.length-1;
		
		for(int i =0; i<n-1;++i)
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
					int sum = nums[left]+nums[right];
					if(sum==-nums[i])
					{
						List<Integer> triplet = Arrays.asList(nums[i],nums[left],nums[right]);
						ans.add(triplet);
						left++;
						right--;
						while(left<n && nums[left]==nums[left-1])
						{
							left++;
						}
						while(right<0 && nums[right]==nums[right+1])
						{
							right--;
						}
					}
					else if(sum < -nums[i])
					{
						left++;
					}
					else
					{
						right--;
					}
				}
			}
		}
		
		return ans;
	}
}