

public class DoublyLinkList {
	Node head = null;

	public void addFromStart(int e) {
		Node n = new Node(e);
		n.prev = null;
		if (head == null) {
			n.next = null;
			head = n;
		} else {
			n.next = head;
			head.prev = n;
			head = n;
		}
	}

	public void addFromEnd(int e) {
		Node n = new Node(e);
		n.next = null;
		if (head == null) {
			n.prev = null;
			head = n;
		} else {
			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}
			n.prev = temp;
			temp.next = n;
		}
	}

	public void addAtPosition(int e, int p) {
		Node n = new Node(e);

		if (p == 0) {

			if (head != null) {
				head.prev = n;
			}
			n.next = head;
			n.prev = null;
			head = n;
			return;
		}

		Node temp = head;

		for (int i = 2; i <= p; i++) {
			if (temp == null) {
				System.out.println("Position not Exist!!");
				return;
			}
			temp = temp.next;
		}

		n.next = temp.next;
		n.prev = temp;

		if (temp.next != null) {
			temp.next.prev = n;
		}
		temp.next = n;
	}

	
	public void deleteFromStart()
	{
		if(head==null)
		{
			System.out.println("List is empty");
			return;
		}else if(head.next == null)
		{
			head = null;
		}
		else
		{
			head.next.prev = null;
			head=head.next;
		}
	}
	
	public void deleteFromEnd()
	{
		if(head==null)
		{
			System.out.println("List is empty");
			return;
		}else if(head.next == null)
		{
			head = null;
		}else
		{
			Node temp = new Node();
			while(temp.next !=null)
			{
				temp = temp.next ;
			}
			temp.prev.next=null;
		}
	}
	
	public void deleteAtposition(int p)
	{
		if(head==null)
		{
			System.out.println("List is empty");
			return;
		}else if(p==0) 
		{
			if(head.next==null)
			{
				head=null;
			}
			else
			{
				head= head.next;
				head.prev =null;
			}
		}else
		{
			int c=1;
			Node temp = head;
			Node temp1 = head.next;
			while(c<p)
				{
					if(temp1 ==null)
						{
							System.out.println("Position not Exists!!");
							return;
						}
					temp=temp1;
					temp1=temp1.next;
					c++;
				}
			if(temp1 ==null)
				{
					System.out.println("Position not Exists!!");
					return;
				}
			temp.next=temp1.next;
			if(temp1.next!=null)
				{	
					temp1.next.prev =temp;
				}
		}
	}
	
	public void print() {
		if (head == null) {
			System.out.println("List is Empty");
		}
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " > ");
			temp = temp.next;
		}
		System.out.println();
	}

}