package tester;

import java.util.LinkedList;

/**
 * 这个解决方案是不是有点……作弊？是的。
 * 尤其令审美主义者震惊的是，这个所谓的
 * ArrayDeque 实际上使用的是 LinkedList。太糟了！
 */
public class ArrayDequeSolution<Item> extends LinkedList<Item> {
    public void printDeque() {
        System.out.println("dummy");
    }

    public Item getRecursive(int i) {
        return get(i);
    }

    public Item removeFirst() {
        try {
            return super.removeFirst();
        } catch (NullPointerException e) {
            return null;
        }
    }

    public Item removeLast() {
        try {
            return super.removeLast();
        } catch (NullPointerException e) {
            return null;
        }
    }
}
