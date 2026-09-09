package randomizedtest;

/** 基于数组的列表。
 *  @author Josh Hug
 */

//         0 1  2 3 4 5 6 7
// items（元素）: [6 9 -1 2 0 0 0 0 ...]
// size（大小）: 5

/* 不变式：
 addLast：下一个要添加的元素将放入位置 size
 getLast：要返回的元素位于位置 size - 1
 size：列表中的元素数量应为 size。
*/

public class AListNoResizing<Item> {
    private Item[] items;
    private int size;

    /** 创建一个空列表。 */
    public AListNoResizing() {
        items = (Item[]) new Object[1000];
        size = 0;
    }

    /** 将 X 插入列表末尾。 */
    public void addLast(Item x) {
        items[size] = x;
        size = size + 1;
    }

    /** 返回列表末尾的元素。 */
    public Item getLast() {
        return items[size - 1];
    }
    /** 获取列表中的第 i 个元素（0 表示最前端）。 */
    public Item get(int i) {
        return items[i];
    }

    /** 返回列表中的元素数量。 */
    public int size() {
        return size;
    }

    /** 删除列表末尾的元素并
      * 返回被删除的元素。 */
    public Item removeLast() {
        Item x = getLast();
        items[size - 1] = null;
        size = size - 1;
        return x;
    }
}
