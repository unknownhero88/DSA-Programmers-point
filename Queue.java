class Queue
{
int maxSize=5;
int f=-1;
int r=-1;
int Queue[]= new int[maxSize];

void enqueue(int e)
{
if(r==maxSize-1)
{
System.out.println("Overflow");
return;
}
if(f==-1 && r==-1)
{
f=0;
r=0;
Queue[r]=e;
}
else
{
r++;
Queue[r]=e;
}
}

void dequeue()
{
if(f==-1)
{
System.out.println("Underflow");
}
else if(f==maxSize-1)
{
f=-1;
r=-1;
}
else
{
f++;
}
}

void show()
{
if(f==-1)
{
System.out.println("UnderFlow");
}
else{
for(int i=f;i<=r;i++)
{
System.out.print(Queue[i]+" ");
}
System.out.println();
}
}
}