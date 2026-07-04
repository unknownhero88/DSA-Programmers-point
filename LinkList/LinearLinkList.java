

public class LinearLinkList {
	Node head = null;

// Insertion from Beginning
	public void addBegin(int x) {
		Node n = new Node();
		n.data = x;
		if (head == null) {
			head = n;
			n.next = null;
		} else {
			n.next = head;
			head = n;
		}
	}

//Insertion from end
	public void addEnd(int x) {
		Node n = new Node();
		n.data = x;
		if (head == null) {
			head = n;
			n.next = null;
		} else {
			Node t = head;
			while (t.next != null) {
				t = t.next;
			}
			t.next = n;
			n.next = null;
		}
	}

//Insertion at position
	public void addAfter(int x, int y) {
		Node n = new Node();
		n.data = x;
		if (head == null) {
			head = n;
			n.next = null;
		} else {
			Node t = head;
			while (t != null && t.data != y) {
				t = t.next;
			}

			if (t == null) {
				System.out.println("Element not found");
				return;
			}

			n.next = t.next;
			t.next = n;

		}
	}

//Insertion at position
	public void addAtPosition(int e, int p) {
		Node n = new Node();
		n.data = e;
		if (p == 0) {
			n.next = head;
			head = n;
		} else {
			Node temp = head;
			for (int i = 2; i <= p; i++) {
				if (temp.next == null) {
					System.out.println("Position not Exist!!");
					return;
				}
				temp = temp.next;
			}
			n.next = temp.next;
			temp.next = n;
		}
	}

//delete from end 
	public void deleteEnd() {
		if (head == null) {
			System.out.println("List is Empty");
		} else {
			Node t = head;
// Only one node
			if (head.next == null) {
				head = null;
				return;
			}
			while (t.next.next != null) {
				t = t.next;
			}
			t.next = null;
		}
	}

//delete from  Beginning
	public void deleteBigin() {
		if (head == null) {
			System.out.println("List is Empty");
		} else {
			head = head.next;
		}
	}

//delete at position
	public void deleteAfter(int x) {
		if (head == null) {
			System.out.println("List is Empty");
		} else {
			if (head.data == x) {
				head = head.next;
				return;
			}

			Node t = head;
			while (t != null && t.next.data != x) {
				t = t.next;
			}
			t.next = t.next.next;
		}
	}
	
	public void deleteAtPosition(int p)
	{
		if(head==null)
		{
			System.out.println("List is empty");
		}else if(p==0)
		{
			head=head.next;
		}else {
			int c=1;
			Node temp = head;
			Node temp1= head.next;
			while(c<p)
			{
				if(temp1.next==null) 
				{
					System.out.println("position Not Exist!!");
					return;
				}
				temp=temp1;
				temp1=temp1.next;
				c++;
			}
			temp.next =temp1.next;
			
		}
	}

// print LinkList
	public void printList() {
		if (head == null) {
			System.out.println("List is Empty");
			return;
		}
		Node t = head;
		while (t != null) {
			System.out.print(t.data + " > ");
			t = t.next;
		}
		System.out.println("null");
	}

}