package org.java.practice;

public class ThreeSumCloset 
{
	public static void main(String[] args)
	{
		int[] arr = {0,1,2};
		int target = 3;
		int ans = threeSumClosest(arr, target);
		System.out.println(ans);
	}

	static int threeSumClosest(int[] arr, int target)
	{
		int ans =0;
		int prevDiff = Integer.MAX_VALUE;
		int n = arr.length-1;
		for(int i =0; i<n-1;++i)
		{
			int left = i+1;
			int right = n;
			while(left<right)
			{
				int sum = arr[i]+arr[left]+arr[right];
				int diff = Math.abs(target-sum);
				if(diff<prevDiff)
				{
					ans = sum;
					prevDiff = diff;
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
					return ans;
				}
			}
		}
		return ans;
	}
}