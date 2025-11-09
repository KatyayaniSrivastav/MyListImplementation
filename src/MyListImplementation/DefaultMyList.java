package MyListImplementation;

public class DefaultMyList implements MyList  {
	
	  private static class Node {
	        Object data;
	        Node next;
	        Node prev;

	        Node(Object data) {
	            this.data = data;
	        }
	    }

	    private Node head;
	    private Node tail;
	    private int size;

	    @Override
	    public void add(Object e) {
	        Node newNode = new Node(e);
	        if (head == null) {
	            head = tail = newNode;
	        } else {
	            tail.next = newNode;
	            newNode.prev = tail;
	            tail = newNode;
	        }
	        size++;
	    }

	    @Override
	    public void clear() {
	        head = tail = null;
	        size = 0;
	    }

	    @Override
	    public boolean remove(Object o) {
	        Node current = head;
	        while (current != null) {
	            if ((o == null && current.data == null) ||
	                (o != null && o.equals(current.data))) {

	                if (current.prev != null) {
	                    current.prev.next = current.next;
	                } else {
	                    head = current.next;
	                }

	                if (current.next != null) {
	                    current.next.prev = current.prev;
	                } else {
	                    tail = current.prev;
	                }

	                size--;
	                return true;
	            }
	            current = current.next;
	        }
	        return false;
	    }

	    @Override
	    public Object[] toArray() {
	        Object[] result = new Object[size];
	        Node current = head;
	        int index = 0;
	        while (current != null) {
	            result[index++] = current.data;
	            current = current.next;
	        }
	        return result;
	    }

	    @Override
	    public int size() {
	        return size;
	    }

	    @Override
	    public boolean contains(Object o) {
	        Node current = head;
	        while (current != null) {
	            if ((o == null && current.data == null) ||
	                (o != null && o.equals(current.data))) {
	                return true;
	            }
	            current = current.next;
	        }
	        return false;
	    }

	    @Override
	    public boolean containsAll(MyList c) {
	        Object[] other = c.toArray();
	        for (Object obj : other) {
	            if (!this.contains(obj)) {
	                return false;
	            }
	        }
	        return true;
	    }

	    @Override
	    public String toString() {
	        StringBuilder sb = new StringBuilder("{");
	        Node current = head;
	        while (current != null) {
	            sb.append("[").append(current.data).append("]");
	            if (current.next != null) {
	                sb.append(", ");
	            }
	            current = current.next;
	        }
	        sb.append("}");
	        return sb.toString();
	    }


}
