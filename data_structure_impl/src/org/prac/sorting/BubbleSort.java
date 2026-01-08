package org.prac.sorting;

import java.util.Arrays;

public class BubbleSort
{
	public static void main(String[] args) 
	{
//		int [] arr = {43,21,32,2,34,10};
		int [] arr = {1,2,3,4,5};
		isBubble(arr);
		System.out.println(Arrays.toString(arr));
	}
	public static void isBubble(int[] arr)
	{
		boolean isSwapped = false; /// it is for sorted array not iterate multiple time 
		for(int i =0; i<arr.length;++i)
		{
			for(int j = 0;j<arr.length-i-1;++j)
			{
				if(arr[j]>arr[j+1])
				{
					arr[j] = arr[j] ^ arr[j+1];
					arr[j+1] = arr[j] ^ arr[j+1];
					arr[j] = arr[j] ^ arr[j+1];
					isSwapped=true;
				}
			}
			if(!isSwapped)
			{
				break;
			}
		}
	}
}