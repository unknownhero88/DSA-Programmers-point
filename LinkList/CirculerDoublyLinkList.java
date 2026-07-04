public class CirculerDoublyLinkList
{

Node head = null;

public void addFromStart(int e)
{

Node n =new Node(e);
if(head==null)
{
n.next=n;
n.prev=n;

}
else if(head.next==head)
{
n.next=head;
n.prev=head;
head.next=n;
head.prev=n;
}
else
{
n.next=head;
n.prev=head.prev;
head.prev.next=n;
head.prev=n;
}
head=n;
}


public void addFromEnd(int e)
{
Node n = new Node(e);

if(head==null)
{
n.next=n;
n.prev=n;
head=n;
}
else
{
n.next=head;
n.prev=head.prev;
n.prev.next=n;
head.prev=n;
}
}

public void addAtPosition(int e,int p)
{
Node n = new Node(e);
if(head==null && p!=0)
{
System.out.println("Postion Not Exists!!");
return;
}

if(p==0)
{
if(head == null)
{
n.next=n;
n.prev=n;
head = n;
return;
}
n.next=head;
n.prev=head.prev;

head.prev.next =n;
head.prev =n;
head=n;
}
else
{
Node temp = head;
Node temp1 = head.next;
for(int i=1;i<p;i++)
{
if(temp.next==head)
{
System.out.println("Position not exists!!");
return;
}
temp=temp1;
temp1=temp1.next;
}
n.next=temp1;
n.prev=temp;
temp.next=n;
temp1.prev=n;
}
}


public void deleteFromStart()
{
if(head==null)
{
System.out.println("List is Empty!!");
return;
}
else if(head.next == head)
{
head = null;
}
else
{
head.next.prev = head.prev;
head.prev.next= head.next;
head = head.next;
}
}


public void deleteFromEnd()
{
if(head==null)
{
System.out.println("List is Empty!!");
return;
}
else if(head.next == head)
{
head = null;
}
else
{
Node temp = head.prev;
temp.prev.next= head;
head.prev = temp.prev;
}
}

public void deleteAtPosition(int p)
{
if(head==null)
{
System.out.println("List is Empty!!");
return;
}
else if(p==0)
{
if(head.next==head)
{
head=null;
return;
}
head.prev.next = head.next;
head.next.prev = head.prev;
head = head.next;
}
else
{
Node temp = head;
Node temp1 = head.next;
for(int i=1;i<p;i++)
{
if(temp1.next==head)
{
System.out.println("Position not exists");
return;
}
temp=temp1;
temp1=temp1.next;
}

temp1.next.prev=temp;
temp.next=temp1.next;
}
}


public void print()
{
if(head == null)
    {
        System.out.println("List is Empty");
        return;
    }
Node temp = head;

while(temp.next!=head)
{
System.out.print(temp.data+" > ");
temp=temp.next;
}
System.out.println(temp.data);
}
}