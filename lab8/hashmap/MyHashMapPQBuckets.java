package hashmap;

import java.util.Collection;
import java.util.Comparator;
import java.util.PriorityQueue;

/**
 * 使用 Priority Queue 桶的哈希表
 * 优先队列中的元素需要可比较，因此我们将此映射限制为
 * 只允许可比较的键
 *
 * @author Neil Kulkarni
 */
public class MyHashMapPQBuckets<K extends Comparable<K>, V> extends MyHashMap<K, V> {

    /**
     * 使用默认初始大小和负载因子创建底层数组的
     * 构造函数
     */
    public MyHashMapPQBuckets() {
        super();
    }

    /**
     * 创建大小为 initialSize、使用默认负载因子的
     * 底层数组的构造函数
     *
     * @param initialSize 底层数组的初始大小
     */
    public MyHashMapPQBuckets(int initialSize) {
        super(initialSize);
    }

    /**
     * 创建大小为 initialSize 的底层数组的构造函数。
     * 负载因子（元素数 / 桶数）应始终 <= loadFactor
     *
     * @param initialSize 底层数组的初始大小
     * @param maxLoad 最大负载因子
     */
    public MyHashMapPQBuckets(int initialSize, double maxLoad) {
        super(initialSize, maxLoad);
    }

    @Override
    protected Collection<Node> createBucket() {
        // 这是一种新奇的 Java 写法，用直白的话说就是：
        //
        //  “构建一个由 Node 组成的 PriorityQueue；比较两个 Node 时，
        //   使用其键的 compareTo 方法比较它们的键”
        //
        // 请记住，类头中有 K extends Comparable<K>，
        // 因此我们知道这些键已经实现 compareTo 方法
        return new PriorityQueue<>(Comparator.comparing(a -> a.key));
    }
}
