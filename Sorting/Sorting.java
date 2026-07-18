import java.util.Arrays;
public class Sorting 
{

public static int[] insertionSort(int[] arr)
{
for(int i=1;i<arr.length;i++)
{
System.out.println(Arrays.toString(arr));
int key = arr[i];
int j = i - 1;
while(j>=0 && key<arr[j])
{
arr[j+1]=arr[j];
j--;
}
arr[j+1]=key;
}
return arr;
}

public static int[] selectionSort(int[] arr)
{
for(int i = 0;i<arr.length-1;i++)
{
System.out.println(Arrays.toString(arr));

int min=i;
for(int j=i+1;j<arr.length;j++)
{
if(arr[j]<arr[min]) min=j;
}
int temp =arr[i];
arr[i]=arr[min];
arr[min]=temp;

}
return arr;
}

public static int[] boubleSort(int[] arr)
{
for(int i=0;i<arr.length-1;i++)
{
System.out.println(Arrays.toString(arr));
boolean swap = false;
for(int j=0;j<arr.length-i-1;j++)
{
if(arr[j]>arr[j+1])
{
int temp = arr[j];
arr[j]=arr[j+1];
arr[j+1]=temp;
swap=true;
}
}
if(swap==false) break;
}
return arr;
}

public static void main(String[] args) {

    int arr[] = {9,8,7,6,5,4,3,2,1,0};

    System.out.println("Original Array  >> " + Arrays.toString(arr));

    System.out.println("Insertion Sort >> "
            + Arrays.toString(insertionSort(arr.clone())));

    System.out.println("Selection Sort >> "
            + Arrays.toString(selectionSort(arr.clone())));

    System.out.println("Bubble Sort    >> "
            + Arrays.toString(boubleSort(arr.clone())));
}}