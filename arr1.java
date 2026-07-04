import java.util.*;
class arr1
{
public static double getAvg(int ar[])
{
double t=0;
for(int i:ar)
	t+=i;
return t/ar.length;
}
public static int[] multiplyBy10(int ar[])
{
int ar1[]=new int[ar.length];
for(int i=0;i<ar.length;i++)
{
	ar1[i]=ar[i]*10;
}
return ar1;
}

public static boolean searchEelement(int ar[],int x)
{
for(int i=0;i<ar.length;i++)
	if(ar[i]==x)
		return true;
return false;
}
	
public static int MaxEelement(int ar[])
{
int max=ar[0];
for(int i:ar)
	max=Math.max(i,max); 
return max;
}

public static int MinEelement(int ar[])
{
int min=ar[0];
for(int i:ar)
	min=Math.min(i,min);
return min;
}

public static String Sum(int ar[])
{
int s1=0;
int s2=0;
for(int i:ar)
{
if(i>0)
{
s1+=i;
}
else
{
s2+=i;
}
}
String s=s1+" "+s2;
return s;
}

public static String count01(int ar[])
{
int c1=0,c2=0;
for(int i:ar)
{
if(i==0)
	c1++;
else if(i==1)
	c2++;
}
return c1+" "+c2;
}

public static int firstUn(int ar[])
{
for(int i=0;i<ar.length&&i+1<ar.length;i++)
{
if(ar[i]>=ar[i+1])
return ar[i];
}
return -1;
}

public static void swapAltEele(int []ar)
{
for(int i=0;i<ar.length;i+=2)
{
int temp =ar[i];
ar[i]=ar[i+1];
ar[i+1]=temp;
}
}

public static List<Integer> arrInter(int ar1[],int ar2[])
{

List<Integer> inter= new ArrayList<Integer>();

for(int i=0;i<ar1.length;i++)
{
for(int j=0;j<ar2.length;j++)
{
if(ar1[i]==ar2[j])
{
inter.add(ar1[i]);

break;
}
}
}
return inter;
}

public static void printExtremEnds(int ar[])
{
int n=ar.length;
int i=0;
int j=n-1;
while(i<=j)
{
System.out.print(ar[i]+" "+ar[j]+" ");
i++;
j--;
}
}

public static void main(String...gg)
{
Scanner sc = new java.util.Scanner(System.in);

int ar[] = {-100,2,103,-4,506,-72,7,-8,76,-41};
System.out.println(getAvg(ar));
int ar1[]=multiplyBy10(ar);
System.out.println(Arrays.toString(ar1));
System.out.print("Enter an Number : ");
//int x=sc.nextInt();
System.out.println(searchEelement(ar,9));
System.out.println(MaxEelement(ar));
System.out.println(MinEelement(ar));
System.out.println(Sum(ar));
int arr01[] = {1,0,1,0,1,0,0,0};
System.out.println(count01(arr01));
int arrUn[] = {1,2,3,4,5,7,6,8,9};
System.out.println(firstUn(arrUn));
int ar2[]={1,2,3,4,5,6};
swapAltEele(ar2);
System.out.println(Arrays.toString(ar2));
int ar3[]={1,2,3,4,5,6};
int ar4[]={2,5,6,8,9,10};
System.out.println(arrInter(ar3,ar4));
printExtremEnds(ar3);
}
}