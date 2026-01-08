package org.java.twoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TripletSum
{
	public static void main(String[] args)
	{
		// -1,0,1,2,-1,-4 ---- 0,1,1
		int arr[] =
		{ -1, 0, 1, 2, -1, -4 };
		// -4,-1,-1,0,1,2
		// List<List<Integer>> ans = bruteForce(arr);
		List<List<Integer>> ans = twoPointer(arr);
		System.out.println(ans);
	}

	static List<List<Integer>> bruteForce(int[] arr)
	{
		List<List<Integer>> list = new ArrayList<List<Integer>>();
		Set<List<Integer>> set = new HashSet<List<Integer>>();
		for (int i = 0; i < arr.length; ++i)
		{
			for (int j = i + 1; j < arr.length; ++j)
			{
				for (int k = j + 1; k < arr.length; ++k)
				{
					if (arr[i] + arr[j] + arr[k] == 0)
					{
						List<Integer> triplet = Arrays.asList(arr[i], arr[j], arr[k]);

						Collections.sort(triplet);

						// add to set to avoid duplicates
						if (set.add(triplet))
						{
							list.add(triplet);
						}
					}
				}
			}
		}
		return list;
	}

	static List<List<Integer>> twoPointer(int[] arr)
	{
		List<List<Integer>> ans = new ArrayList<List<Integer>>();
		Arrays.sort(arr);
		int n = arr.length - 1;
		for (int i = 0; i < arr.length - 2; ++i)
		{
			int j = i + 1;
			int k = n;
			if (i > 0 && arr[i] == arr[i - 1])
			{
				continue;
			}
			else
			{
				while (j < k)
				{
					int sum = arr[j] + arr[k];
					if (sum == -arr[i])
					{
						List<Integer> triplet = Arrays.asList(arr[i], arr[j], arr[k]);
						ans.add(triplet);
						j++;
						k--;
						while (j < n && arr[j] == arr[j + 1])
						{
							j++;
						}
						while (k < 0 && arr[k] == arr[k - 1])
						{
							k--;
						}
					}
					else if (sum < -arr[i])
					{
						j++;
					}
					else
					{
						k--;
					}
				}

			}
		}
		return ans;
	}
}
