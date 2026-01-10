package org.java.twoPointer;

import java.util.Arrays;

public class TripletWithSimilarSum 
{
	public static void main(String[] args)
	{
//		long arr[]= {-2, 0, 1, 3};
		long arr[] = {5, 1, 3, 4, 7};
		int n = arr.length-1;
		int sum = 12;
		long ans = countTriplets(n, sum, arr);
		System.out.println("ans is " + ans);
		
	}

	static long countTriplets(int n, int sum, long arr[]) 
    {
		Arrays.sort(arr);
		long ans = 0;
		for(int i = 0; i<n-1;++i)
		{
			int left = i+1;
			int right = n;
			while(left<right)
			{
				long add = arr[i]+arr[left]+arr[right];
				if(add>=sum)
				{
					right--;
				}
				else
				{
					ans +=(right-left);
					left++;
				}
			}
		}
		return ans;
    }
}