import java.util.*;

class arr2
{

public static int[] arrReverse(int []ar)
{
int arr1[]=new int[ar.length];
int j=0;
for(int i=ar.length-1;i>=0;i--)
{
arr1[j++]=ar[i];
}
return arr1;
}

public static int[] arrReverse2(int []ar)
{
int ar1[]=ar;
int n = ar1.length;
int i=0;
int j=n-1;
while(i<=j)
{
int temp = ar1[i];
ar1[i]=ar1[j];
ar1[j]=temp;
i++;
j--;
}
return ar1;
}

public static int[] sortArray(int arr[])
{
int n1=0;
for(int i:arr)
{
if(i==1)n1++;
}
for(int i=0;i<arr.length;i++)
{
if((i<=n1))
{
arr[i]=0;
}else{
arr[i]=1;
}
}
return arr;
}

public static int[] sortArray2(int arr[])
{
int n = arr.length;
int i = 0;
int j = n-1;

while(i<j)
{
if(arr[i]==1 && arr[j]==0)
{
arr[i]=0;
arr[j]=1;
}
if(arr[i]==0) i++;
if(arr[j]==1) j--;
}
return arr;
}

public static int missingNum(int []arr)
{
int n = arr.length;
int xor=0;
for(int i:arr) xor^=i;
for(int i=0;i<=n;i++)xor^=i;
return xor;
}

public static int uniqueEle(int []arr)
{
int ans=0;
for(int i:arr)
{

	ans^=i;
}
return ans;
}

public static int[] sortArray3(int ar[])
{
int n=ar.length;
int i=0;
int j=0;
int k=n-1;
while(j<=k)
{
if(ar[j]==0)
{
int temp=ar[j];
ar[j]=ar[i];
ar[i]=temp;
i++;
j++;
}
if(ar[j]==1)j++;
if(ar[j]==2)
{
int temp=ar[j];
ar[j]=ar[k];
ar[k]=temp;
k--;
}
}
return ar;
}

public static void main(String...gg)
{
int arr [] = {0,1,2,3,4,5,7,8};
int arrRe[] = arrReverse(arr);
System.out.println(Arrays.toString(arrRe));
int arrRe2[] = arrReverse2(arr);
System.out.println(Arrays.toString(arrRe2));
int arr01[]={0,0,1,1,0,0,1,0,1};
int arr10[]=arr01;
System.out.println(Arrays.toString(sortArray(arr01)));

System.out.println(Arrays.toString(sortArray2(arr10)));
System.out.println(missingNum(arr));

int arr1[]={2,3,5,4,5,3,4};
System.out.println(uniqueEle(arr1));

int arr2[]={1,2,0,2,1,0,0,2,1,2,0};
System.out.println(Arrays.toString(sortArray3(arr2)));

}
}