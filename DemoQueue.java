class DemoQueue
{
public static void main(String...gg)
{
var q = new Cqueue();
var sc = new java.util.Scanner(System.in);
int ch;
do
{
System.out.println("1. Enqueue\n2. Dequeue\n3. Show\n5. Enqueue front\n4. Exit");
ch=sc.nextInt();
if(ch==4) return;
switch(ch)
{
case 1:
	System.out.print("Enter a No. >>");
	int e=sc.nextInt();
	q.enqueue(e);
	System.out.println();
	break;
case 2:
	q.dequeue();
	break;
case 3:
	q.show();
	break;
case 5:
	System.out.print("Enter a No. >>");
	int f=sc.nextInt();
	q.dequeueFront(f);
	System.out.println();
	break;
case 4:
	break;
}
}while(true);
}
}