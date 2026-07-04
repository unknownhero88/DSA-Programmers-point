class Cqueue
{
int f=-1;
int r=-1;
int maxsize=5;
int Cqueue[]=new int[maxsize];

void enqueue(int e)
{
if(f==(r+1)%maxsize)
{
System.out.println("OverFlow");
return;
}
else if(f==-1&&r==-1)
{
f=0;
r=0;
Cqueue[r]=e;
}
else
{
r=(r+1)%maxsize;
Cqueue[r]=e;
}
}

void dequeue()
{
if(f==-1)
{
System.out.println("Underflow");
return;
}
else if(f==r)
{
f=-1;
r=-1;
}
else
{
f=(f+1)%maxsize;
}
}

void dequeueFront(int e)
{
if((r+1)%maxsize==f)
{
System.out.println("full");
return;
}
else if(f==-1 && r==-1)
{
f=0;
r=0;
Cqueue[f]=e;
}
else if(f==0)
{
f=maxsize-1;
Cqueue[f]=e;
}
else
{
f=f-1;
Cqueue[f]=e;
}
}

void show()
{
if(f==-1)
{
System.out.println("Underflow");
return;
}
else
{
int i=f;
while(i!=r)
{
System.out.print(Cqueue[i]+" ");
i=(i+1)%maxsize;
}
System.out.println(Cqueue[r]);
}
}
}