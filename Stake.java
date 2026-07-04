class Stake
{
int maxSize=5;
int top=-1;
int stake[]=new int[maxSize];
 void push(int e)
{
if(top==maxSize-1)
{
System.out.println("Overflow");
return;
}
top++;
stake[top]=e;
}
 void pop()
{
if(top==-1)
{
System.out.println("Underflow");
return;
}
top--;
}
void show()
{
if(top==-1)
{
System.out.println("Underflow");
return;
}
for(int i=0;i<=top;i++)
{
System.out.println(stake[i]);
}
}
}