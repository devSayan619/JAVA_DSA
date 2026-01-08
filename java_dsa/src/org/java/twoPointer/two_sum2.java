package org.java.twoPointer;

import java.util.Arrays;

public class two_sum2 {

	public static void main(String[] args) {
		int[] arr= {2,7,11,15};
		int target = 9;
		int [] ans = twoSumBrute(arr,target);
		int [] ans2 = twoSumOptimize(arr,target);
		System.out.println(Arrays.toString(ans));
		System.out.println(Arrays.toString(ans2));
	}

	static int[] twoSumOptimize(int[] number, int target) {
		int i =0,j=number.length-1;
		while(i<j)
		{
			int sum=number[i]+number[j];
			if(sum>target)
			{
				j--;
			}
			else if(sum<target)
			{
				i++;
			}
			else
			{
				return new int[] {i+1,j+1};
			}
		}
		return new int[] {-1,-1};
	}

	static int[] twoSumBrute(int[] numbers,int target)
	{
		int size = numbers.length;
		for(int i =0; i<size-1;++i)
		{
			int find = target-numbers[i];
			for(int j=i+1; j<size;++j)
			{
				if(find == numbers[j])
				{
					return new int[]{i+1,j+1};
				}
			}
		}
		return new int[]{0,0};
	}

}
