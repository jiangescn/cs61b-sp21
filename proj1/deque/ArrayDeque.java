package deque;

public class ArrayDeque<T>
{
    private T[] items;
    private int count;
    private int nextFirst;
    private int nextLast;

    public ArrayDeque()
    {
        items = (T[]) new Object[8];
        count = 0;
        nextFirst = 3;
        nextLast = 4;
    }

    private int minusOne(int idx)
    {
        if(idx == 0)
        {
            return items.length - 1;
        }
        return idx - 1;
    }

    private int plusOne(int idx)
    {
        if(idx == items.length - 1)
        {
            return 0;
        }
        return idx + 1;
    }

    public T get(int idx)
    {
        if (idx < 0 || idx >= count)
        {
            return null;
        }

        int firstIndex = plusOne(nextFirst);
        int actualIndex = (firstIndex + idx) % items.length;

        return items[actualIndex];
    }

    private void resize(int newSize)
    {
        T[] newItems = (T[]) new Object[newSize];
        int start = newSize / 4;

        for (int i = 0; i < count; i++)
        {
            int oldIdx = (plusOne(nextFirst) + i) % items.length;
            newItems[start + i] = items[oldIdx];
        }
        items = newItems;
        nextFirst = start - 1;
        nextLast = start + count;
    }

    public void addFirst(T item)
    {
        if(count == items.length)
        {
            resize(items.length * 2);
        }
        items[nextFirst] = item;
        nextFirst = minusOne(nextFirst);
        count++;
    }


    public void addLast(T item)
    {
        if(count == items.length)
        {
            resize(items.length * 2);
        }
        items[nextLast] = item;
        nextLast = plusOne(nextLast);
        count++;
    }

    public boolean isEmpty()
    {
        return count == 0;
    }

    public int size()
    {
        return count;
    }

    public void printDeque()
    {
        int idx = plusOne(nextFirst);
        for (int i = 0; i < count; i++)
        {
            System.out.print(items[idx] + " ");
            idx = plusOne(idx);
        }
        System.out.println();
    }

    public T removeFirst()
    {
        if(isEmpty())
        {
            return null;
        }
        int firstIndex = plusOne(nextFirst);
        T rev = items[firstIndex];
        items[firstIndex] = null;
        nextFirst = plusOne(nextFirst);
        count -= 1;

        if(items.length >= 16 && count * 4 < items.length)
        {
            resize(items.length / 2);
        }

        return rev;
    }

    public T removeLast()
    {
        if(isEmpty())
        {
            return null;
        }
        int lastIndex = minusOne(nextLast);
        T rev = items[lastIndex];
        items[lastIndex] = null;
        nextLast = minusOne(nextLast);
        count -= 1;

        if(items.length >= 16 && count * 4 < items.length)
        {
            resize(items.length / 2);
        }
        return rev;
    }
}
