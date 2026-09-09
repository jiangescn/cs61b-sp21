package hashmap;

import java.util.HashSet;
import java.util.Collection;

/**
 * 使用 Hash Set 桶的哈希表（真奇妙！）
 * @author Neil Kulkarni
 */
public class MyHashMapHSBuckets<K, V> extends MyHashMap<K, V> {

    /**
     * 使用默认初始大小和负载因子创建底层数组的
     * 构造函数
     */
    public MyHashMapHSBuckets() {
        super();
    }

    /**
     * 创建大小为 initialSize、使用默认负载因子的
     * 底层数组的构造函数
     *
     * @param initialSize 底层数组的初始大小
     */
    public MyHashMapHSBuckets(int initialSize) {
        super(initialSize);
    }

    /**
     * 创建大小为 initialSize 的底层数组的构造函数。
     * 负载因子（元素数 / 桶数）应始终 <= loadFactor
     *
     * @param initialSize 底层数组的初始大小
     * @param maxLoad 最大负载因子
     */
    public MyHashMapHSBuckets(int initialSize, double maxLoad) {
        super(initialSize, maxLoad);
    }

    @Override
    protected Collection<Node> createBucket() {
        return new HashSet<>();
    }
}
