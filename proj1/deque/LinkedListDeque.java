package deque;

public class LinkedListDeque<T> implements Deque<T>
{
    private class IntNode
    {
        public T item;
        public IntNode next;
        public IntNode pre;

        public IntNode(T i, IntNode pre, IntNode next)
        {
            item = i;
            this.pre = pre;
            this.next = next;
        }
    }

    private IntNode last_sentinel;
    private IntNode first_sentinel;
    int count = 0;

    public LinkedListDeque()
    {
        last_sentinel = new IntNode(null, null, null);
        first_sentinel = new IntNode(null, null, last_sentinel);

        last_sentinel.pre = first_sentinel;
        count = 0;
    }

    @Override
    public void addFirst(T item)
    {
        IntNode oldFirstNode = first_sentinel.next;
        first_sentinel.next = new IntNode (item, first_sentinel, oldFirstNode);
        oldFirstNode.pre = first_sentinel.next;
        count += 1;
    }

    @Override
    public void addLast(T item)
    {
        IntNode oldLastNode = last_sentinel.pre;
        last_sentinel.pre = new IntNode(item, oldLastNode, last_sentinel);
        oldLastNode.next = last_sentinel.pre;
        count += 1;
    }


    @Override
    public int size()
    {
        return count;
    }

    @Override
    public void printDeque()
    {
        IntNode curr = first_sentinel.next;
        while(curr.next != null)
        {
            System.out.print(curr.item + " ");
            curr = curr.next;
        }
        System.out.println();
    }

    @Override
    public T removeFirst()
    {
        if(count == 0)
        {
            return null;
        }

        T rev = first_sentinel.next.item;
        first_sentinel.next = first_sentinel.next.next;
        first_sentinel.next.pre = first_sentinel;

        count -= 1;
        return rev;
    }

    @Override
    public T removeLast()
    {
        if(count == 0)
        {
            return null;
        }

        T rev = last_sentinel.pre.item;
        last_sentinel.pre = last_sentinel.pre.pre;
        last_sentinel.pre.next = last_sentinel;

        count -= 1;
        return rev;
    }

    @Override
    public T get(int idx)
    {
        if (idx < 0 || idx >= count)
        {
            return null;
        }

        IntNode curr = first_sentinel.next;
        int i = 0;
        while(i < idx)
        {
            i += 1;
            curr = curr.next;
        }
        return curr.item;
    }

    public static void main(String[] args)
    {
        LinkedListDeque<Integer> dq = new LinkedListDeque<Integer>();
        dq.addFirst(1);
        dq.addFirst(2);
        dq.addFirst(3);
        dq.printDeque();
        dq.printDeque();
    }

    public T getRecursive(int index)
    {
        if(index < 0 || index >= count)
        {
            return null;
        }
        return getRecursiveHelper(first_sentinel.next, index);
    }

    private T getRecursiveHelper(IntNode curr, int index)
    {
        if(index == 0)
        {
            return curr.item;
        }
        return getRecursiveHelper(curr.next, index - 1);
    }
}
