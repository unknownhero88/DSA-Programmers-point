import java.util.*;
class arr4
{
static int[] arratP(int arr[],int p)
{
int n = arr.length-1;
int arr1[] = new int[n];
if(p>arr.length-1)
{
System.out.println("invalid index");
}
for(int i=0;i<=arr1.length;i++)
{
if(i<p) arr1[i]=arr[i];
else if(i>p) arr1[i-1]=arr[i];
}
return arr1;
}

static void max(int[] arr)
{
int l =0;
int r = arr.length-1;
int m=0;
int c=0;
while(l<r)
{
c++;
m= (l+r)/2;
System.out.println("l="+l+" r="+r+" m="+m+"ar[l]="+arr[l]);

if(arr[m]>arr[r]) l=m+1;
else r=m;
}
System.out.println("l="+l+" r="+r+" m="+m+"ar[l]="+arr[l]);

System.out.println(l+"->"+arr[l]+" "+c);
}
static int bin(int []arr, int x)
{
int l=0;
int r=arr.length-1;

while(l<=r)
{
int m =(l+r)/2;
System.out.println("l="+l+" r="+r+" m="+m+"ar[l]="+arr[l]);

if(arr[m]==x) return m;
else if (arr[m]<x) l=m+1;
else r=m-1;
}
return -1;
}

public static void main(String...gg)
{
/*
int arr[] ={1,2,3,4,5,6,7,8,9,10};
int p=new java.util.Scanner(System.in).nextInt();
int ans[]=arratP(arr,p);
System.out.println(Arrays.toString(ans));
*/
int arr[] = {4,5,6,7,8,1,2,3};
max(arr);
int arr1[] ={1,2,3,4,5,6,7,8,9,10};
max(arr1);
System.out.println(bin(arr1,6));

}
}