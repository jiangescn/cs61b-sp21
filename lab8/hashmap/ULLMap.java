package hashmap;

import java.util.Iterator;
import java.util.Set;

/**
 * 使用链表存储键值对的数据结构。
 * 任意键在字典中最多只能出现一次，但值可以出现多次。
 * 关键操作是 get(key)、put(key, value) 和 contains(key) 方法。与某个键
 * 关联的值，是最后一次使用该键调用 put 时传入的值。
 */
public class ULLMap<K, V>  implements Map61B<K, V> {
    int size = 0;

    /** 返回与 KEY 对应的值；如果不存在这样的值，则返回 null。 */
    public V get(K key) {
        if (list == null) {
            return null;
        }
        Entry lookup = list.get(key);
        if (lookup == null) {
            return null;
        }
        return lookup.val;
    }

    @Override
    public int size() {
        return size;
    }

    /** 删除此映射中的所有映射关系。 */
    @Override
    public void clear() {
        size = 0;
        list = null;
    }

    /**
     * 将 KEY 和 VALUE 组成的键值对插入此字典，
     * 如果 KEY 已关联旧值，则替换该值。
     */
    public void put(K key, V val) {
        if (list != null) {
            Entry lookup = list.get(key);
            if (lookup == null) {
                list = new Entry(key, val, list);
                size = size + 1;
            } else {
                lookup.val = val;
            }
        } else {
            list = new Entry(key, val, list);
            size = size + 1;
        }
    }

    /**
     * 当且仅当此字典中某个键值对的键为 KEY 时，
     * 返回 true。
     */
    public boolean containsKey(K key) {
        if (list == null) {
            return false;
        }
        return list.get(key) != null;
    }

    @Override
    public Iterator<K> iterator() {
        return new ULLMapIter();
    }

    /**
     * 键和值存储在由 Entry 对象构成的链表中。
     * 此变量存储该链表中的第一对。
     */
    private Entry list;

    /**
     * 表示存储字典键值对的链表中的一个节点。
     */
    private class Entry {
        
        /**
         * 将 KEY 存为此键值对的键，将 VAL 存为值，并将
         * NEXT 存为链表中的下一个节点。
         */
        Entry(K k, V v, Entry n) {
            key = k;
            val = v;
            next = n;
        }

        /**
         * 返回此键值对链表中键等于 KEY 的 Entry；
         * 如果不存在这样的 Entry，则返回 null。
         */
        Entry get(K k) {
            if (k != null && k.equals(key)) {
                return this;
            }
            if (next == null) {
                return null;
            }
            return next.get(k);
        }

        /** 存储列表中此节点所含键值对的键。 */
        K key;
        /** 存储列表中此节点所含键值对的值。 */
        V val;
        /** 存储链表中的下一个 Entry。 */
        Entry next;
        
    }

    /** 遍历字典中各个键的迭代器。 */
    private class ULLMapIter implements Iterator<K> {

        /**
         * 将 cur 设为存储键值对的链表中的第一个节点，
         * 以创建新的 ULLMapIter。
         */
        ULLMapIter() {
            cur = list;
        }

        @Override
        public boolean hasNext() {
            return cur != null;
        }
       
        @Override
        public K next() {
            K ret = cur.key;
            cur = cur.next;
            return ret;
        }


        /** 存储当前键值对。 */
        private Entry cur;
    
    }

    @Override
    public V remove(K key) {
        throw new UnsupportedOperationException();
    }

    @Override
    public V remove(K key, V value) {
        throw new UnsupportedOperationException();
    }

    @Override
    public Set<K> keySet() {
        throw new UnsupportedOperationException();
    }

}

