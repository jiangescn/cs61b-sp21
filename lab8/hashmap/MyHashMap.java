package hashmap;

import java.util.Collection;

/**
 *  以哈希表为底层的 Map 实现。在最佳情况下，通过 get()、remove() 和 put()
 *  访问元素可达到均摊常数时间。
 *
 *  假定永远不会插入 null 键，并且执行 remove() 时不会缩小容量。
 *  @author 在此处填写你的姓名
 */
public class MyHashMap<K, V> implements Map61B<K, V> {

    /**
     * 用于存储键/值对的 protected 辅助类。
     * protected 修饰符允许子类访问。
     */
    protected class Node {
        K key;
        V value;

        Node(K k, V v) {
            key = k;
            value = v;
        }
    }

    /* 实例变量 */
    private Collection<Node>[] buckets;
    // 你或许还应该再定义一些！

    /** 构造函数 */
    public MyHashMap() { }

    public MyHashMap(int initialSize) { }

    /**
     * 创建大小为 initialSize 的底层数组的 MyHashMap 构造函数。
     * 负载因子（元素数 / 桶数）应始终 <= loadFactor
     *
     * @param initialSize 底层数组的初始大小
     * @param maxLoad 最大负载因子
     */
    public MyHashMap(int initialSize, double maxLoad) { }

    /**
     * 返回一个要放入哈希表桶的新节点。
     */
    private Node createNode(K key, V value) {
        return null;
    }

    /**
     * 返回一个用作哈希表桶的数据结构。
     *
     * 对哈希表桶的唯一要求是我们能够：
     *  1. 插入元素（`add` 方法）
     *  2. 删除元素（`remove` 方法）
     *  3. 遍历元素（`iterator` 方法）
     *
     * java.util.Collection 支持上述每个方法。
     * Java 中的大多数数据结构都继承自 Collection，因此我们
     * 几乎可以使用任何数据结构作为桶。
     *
     * 重写此方法即可使用不同的数据结构
     * 作为底层桶类型。
     *
     * 请务必调用此工厂方法，不要使用 NEW 运算符创建
     * 你自己的桶数据结构！
     */
    protected Collection<Node> createBucket() {
        return null;
    }

    /**
     * 返回一个作为哈希表底层的表。正如上面的注释所述，
     * 此表可以是 Collection 对象的数组。
     *
     * 创建表时请务必调用此工厂方法，
     * 以确保所有桶类型都是 JAVA.UTIL.COLLECTION
     *
     * @param tableSize 要创建的表的大小
     */
    private Collection<Node>[] createTable(int tableSize) {
        return null;
    }

    // TODO：实现下面的 Map61B 接口方法
    // 在你完成之前，代码无法编译！

}
