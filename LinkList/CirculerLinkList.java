public class CirculerLinkList {

	Node head = null;

	public int size() {
		int c = 1;
		if (head == null)
			return 0;
		Node temp = head;
		while (temp.next != head) {
			temp = temp.next;
			c++;
		}
		return c;
	}

	public void addFromStart(int e) {
		Node n = new Node(e);
		if (head == null) {
			head = n;
			n.next = head;
		} else {
			n.next = head;
			Node temp = head;
			while (temp.next != head) {
				temp = temp.next;
			}
			temp.next = n;
			head = n;
		}
	}

	public void addFromEnd(int e) {
		Node n = new Node(e);
		if (head == null) {
			head = n;
			n.next = head;
		} else {
			Node temp = head;
			n.next = head;
			while (temp.next != head) {
				temp = temp.next;
			}
			temp.next = n;
		}
	}

	public void addAtPosition(int e, int p) {
		Node n = new Node(e);
		if (p == 0) {
			n.next = head;
			Node temp = head;
			while (temp.next != head) {
				temp = temp.next;
			}
			temp.next = n;
			head = n;
		} else {
			Node temp = head;
			Node temp1 = temp.next;
			for (int i = 2; i <= p; i++) {
				if (temp.next == head) {
					System.out.println("postion not exist");
					return;
				}
				temp = temp1;
				temp1 = temp1.next;
			}
			n.next = temp.next;
			temp.next = n;
		}

	}

	public void deleteFromStart() {
		if (head == null) {
			System.out.println("List is empty");
			return;
		} else if (head.next == head) {
			head = null;
		} else {
			Node temp = head;
			while (temp.next != head) {
				temp = temp.next;
			}
			temp.next = head.next;
			head = head.next;
		}
	}

	public void deleteFromEnd() {
		if (head == null) {
			System.out.println("List is empty");
			return;
		} else if (head.next == head) {
			head = null;
		} else {
			Node temp = head;
			Node temp1 = head.next;
			while (temp1.next != head) {
				temp = temp1;
				temp1 = temp1.next;
			}
			temp.next = temp1.next;
		}
	}

	public void deleteAtPosition(int p) {
		if (head == null) {
			System.out.println("List is empty");
			return;
		} else if (p == 0) {
			if (head.next == head) {
				head = null;
				return;
			}
			Node temp = head;
			while (temp.next != head) {
				temp = temp.next;
			}
			temp.next = head.next;
			head = head.next;
		} else {
			Node temp = head;
			Node temp1 = head.next;
			for (int i = 1; i < p; i++) {
				if (temp1.next == head) {
					System.out.println("Position not exist !!");
					return;
				}
				temp = temp1;
				temp1 = temp1.next;
			}
			temp.next = temp1.next;
		}
	}



	public void print() {
		if (head == null) {
			System.out.println("Empty List");
			return;
		}
		Node temp = head;
		while (temp.next != head) {
			System.out.print(temp.data + ">");
			temp = temp.next;
		}
		System.out.println(temp.data);
	}
}