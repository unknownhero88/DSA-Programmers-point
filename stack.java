class stack
{
int maxSize=5;
int top=-1;
int stack[]=new int[maxSize];
 void push(int e)
{
if(top==maxSize-1)
{
System.out.println("Overflow");
return;
}
top++;
stack[top]=e;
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
System.out.println("");
for(int i=top;i>=0;i--)
{
System.out.println("["+stack[i]+"]");
}
System.out.println();
}
}