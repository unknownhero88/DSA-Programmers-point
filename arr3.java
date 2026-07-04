import java.util.*;

class model{

    int max;
    int min;
    HashMap<Integer,Integer> map;
    model(int max,int min,HashMap<Integer,Integer> map){
        this.max=max;
        this.min=min;
        this.map=map;
    }
}

class arr3
{

public static int[] shift1(int arr[])
{
for(int i=arr.length-1;i>0;i--)
{
int temp=arr[i];
arr[i]=arr[i-1];
arr[i-1]=temp;
}
return arr;
} 



public static int[] shiftByk(int arr[],int k)
{
System.out.println(Arrays.toString(arr));

int n=arr.length;
k=k%n;
int ar1[] = new int[k];

for(int i=0;i<k;i++)
{
ar1[i]= arr[n-k+i];
}

for(int i=n-1;i>=k;i--)
{
arr[i]=arr[i-k];
}

for(int i=0;i<k;i++)
{
arr[i]=ar1[i];
}

return arr;
}

public static void printExt(int []ar)
{
int n=ar.length;
int i=0;
int j=n-1;

while(i<=j)
{
if(i==j)
{
System.out.println(ar[i]);
return;
}
else
{
System.out.print(ar[i]+" ");
i++;
System.out.print(ar[j]+" ");
j--;
}
}
System.out.println();
}

public static int modeArr(int []arr)
{
HashMap<Integer,Integer> HM = new HashMap<>();

for(int i:arr)
{
HM.put(i,HM.getOrDefault(i,0)+1);
}

int max =Integer.MIN_VALUE;
for (int i = 1; i < HM.size(); i++)
{
    max=Math.max(max,HM.get(i));
}
return max;
}

public static model HighLowFreq(int[] arr)
{
    HashMap<Integer,Integer> HM = new HashMap<>();
    for(int i:arr)
    {
        HM.put(i,HM.getOrDefault(i,0)+1);

    }

    int max =Integer.MIN_VALUE;
    int min =Integer.MAX_VALUE;

    for(int i:HM.keySet())
    {
        max=Math.max(max,HM.get(i));
        min=Math.min(min,HM.get(i));
    }
    return new model(max,min,HM);
}

public static Object[] union(int[] ar1, int[] ar2) {
    ArrayList<Integer> res = new ArrayList<Integer>();
    for(int i=0;i<ar1.length;i++)
    {
        if(!res.contains(ar1[i]))
            res.add(ar1[i]);
    }
    for(int i=0;i<ar2.length;i++)
    {
        if(!res.contains(ar2[i]))
            res.add(ar2[i]);
    }
    res.sort(null);
    return res.toArray();
}

pubic static nonRep(String s)
{

}


public static void main(String...gg)
{
int arr[]={10,20,30,40,50,60,70};
int arr1[]={10,20,30,40,50,60,70};

System.out.println(Arrays.toString(shift1(arr)));
//shiftByk(arr1,3);
System.out.println(Arrays.toString(shiftByk(arr1,4)));
int arr2[]={1,2,3,4,5,6};
int arr3[]={1,2,3,4,5};
printExt(arr2);
printExt(arr3);

int arr4[]={3,1,2,3,2,1,2,3,4,5,6,5,3,2,2,4,5,6,6};
System.out.println(modeArr(arr4));

    model m= HighLowFreq(arr4);
    System.out.println(m.max + " " + m.min);
    for (int i : m.map.keySet())
    {
        System.out.println(i + " " + m.map.get(i));
    }
    System.out.println(Arrays.toString(union(arr4,arr2)));
}


}