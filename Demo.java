class Demo extends stack
{
public static void main(String...gg)
{
stack st = new stack();
var sc = new java.util.Scanner(System.in);
int ch;
do
{
System.out.println("1. Push\n2. Pop\n3. Show\n4. Exit");
ch=sc.nextInt();
if(ch==4)return;
switch(ch)
{
case 1:
	System.out.print("Enter element >> ");
	int e = sc.nextInt();
	st.push(e);
	break;
case 2:
	st.pop();
	break;
case 3:
	st.show();
	break;
case 4:
	return;
}
}while(true);
}
}