package org.java.twoPointer;

public class SquaresSortedArr 
{
	public static void main(String[] args)
	{
		int [] arr = {-4,-1,0,3,10};
		int [] ans = sortedSquares(arr);
		
		for(int i = 0 ; i<ans.length;++i)
		{
			System.out.println(ans[i]);
		}
	}
	
//	static int[] sorteSquaresTwoPointer(int [] nums)
//	{
//		ArrayList<Integer> neg = new ArrayList<Integer>();
//		ArrayList<Integer> pos = new ArrayList<Integer>();
//	}

	static int[] sortedSquares(int[] nums)
	{
		int [] ans = new int[nums.length];
		int left=0;
		int right = nums.length-1;
		for(int i = nums.length-1; i >= 0;--i)
		{
			if(Math.abs(nums[left])>Math.abs(nums[right]))
			{
				ans[i] =(int) Math.pow(nums[left], 2);
				left++;
			}
			else
			{
				ans[i] = (int) Math.pow(nums[right], 2);
				right--;
			}
		}
		return ans;
	}
}