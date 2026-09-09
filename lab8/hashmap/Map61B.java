package hashmap;

import java.util.Set;
/**
 * 你的 hashmap.MyHashMap 实现应实现此接口。为此，请在 "public class..."
 * 声明末尾添加 "implements hashmap.Map61B<K, V>"，不过如果愿意，
 * 也可以使用其他形式类型参数。
 */
public interface Map61B<K, V> extends Iterable<K> {
    /** 删除此映射中的所有映射关系。 */
    void clear();

    /** 如果此映射包含指定键的映射关系，则返回 true。 */
    boolean containsKey(K key);

    /**
     * 返回指定键所映射到的值；如果此映射不包含该键的映射关系，
     * 则返回 null。
     */
    V get(K key);

    /** 返回此映射中的键值映射关系数量。 */
    int size();

    /**
     * 在此映射中将指定值与指定键关联。
     * 如果此映射之前已包含该键的映射关系，
     * 则替换旧值。
     */
    void put(K key, V value);

    /** 返回此映射所含键的 Set 视图。 */
    Set<K> keySet();

    /**
     * 如果指定键的映射关系存在，则将其从此映射中删除。
     * Lab 8 不要求实现。如果不实现此方法，请抛出
     * UnsupportedOperationException。
     */
    V remove(K key);

    /**
     * 仅当指定键当前映射到指定值时，才删除该键的条目。
     * Lab 8 不要求实现。如果不实现此方法，
     * 请抛出 UnsupportedOperationException。
     */
    V remove(K key, V value);
}

