package com.dj;

public class mergeSort {

    static void conquer(int[] arr, int s, int mid, int e)
    {
        int[] merge = new int[e-s+1];

        int ind1 = s;
        int ind2 = mid+1;
        int x  = 0;

        while(ind1<=mid && ind2<=e)
        {
            if(arr[ind1] <= arr[ind2])
            {
                merge[x++] = arr[ind1++];
            }
            else{
                merge[x++] = arr[ind2++];
            }
        }
        while(ind1 <= mid)
        {
            merge[x++] = arr[ind1++];
        }
        while(ind2<=e)
        {
            merge[x++] = arr[ind2++];
        }

        for(int i=0, j = s; i<merge.length; i++,j++)
        {
            arr[j] = merge[i];
        }
    }

    static void divide(int[] arr, int s, int e)
    {
        if(s>=e) {
            return;
        }
        int mid = s+(e-s)/2;

        divide(arr,s,mid);
        divide(arr,mid+1,e);
        conquer(arr,s,mid,e);
    }

    public static void main(String[] Args)
    {
        int[] arr= {6,9,71,0,2,36,5};
        int n = arr.length;

        divide(arr,0,n-1);
        for(int i =0;i<n; i++)
        {
            System.out.println(arr[i]+ " ");
        }
        System.out.println();
    }

}
