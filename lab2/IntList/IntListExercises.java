package IntList;

public class IntListExercises {

    /**
     * A 部分：（有缺陷的）修改型方法，将常量 C 加到 IntList 的每个
     * 元素上
     *
     * @param lst 课堂中介绍的 IntList
     */
    public static void addConstant(IntList lst, int c) {
        IntList head = lst;

        while (head != null) {
            head.first += c;
            head = head.rest;
        }
    }

    /**
     * B 部分：有缺陷的方法。对于 L 中的每个节点，如果从 node 开始的列表中的
     * 最大值首位数字与末位数字相同，
     * 就将 node.first 设为零
     *
     * @param L 课堂中介绍的 IntList
     */
    public static void setToZeroIfMaxFEL(IntList L) {
        IntList p = L;
        while (p != null) {
            int curMax = max(p);
            if (firstDigitEqualsLastDigit(curMax)) {
                p.first = 0;
            }
            p = p.rest;
        }
    }

    /** 返回从 L 开始的 IntList 中的最大值。 */
    public static int max(IntList L) {
        int max = L.first;
        IntList p = L.rest;
        while (p != null) {
            if (p.first > max) {
                max = p.first;
            }
            p = p.rest;
        }
        return max;
    }

    /** 如果 x 的末位数字等于
     *  x 的首位数字，则返回 true。
     */
    public static boolean firstDigitEqualsLastDigit(int x) {
        int lastDigit = x % 10;
        while (x >= 10) {
            x = x / 10;
        }
        int firstDigit = x % 10;
        return firstDigit == lastDigit;
    }

    /**
     * C 部分：（有缺陷的）修改型方法，将 IntList 中的每个质数
     * 元素平方。
     *
     * @param lst 课堂中介绍的 IntList
     * @return 如果列表发生了更新，则为 true
     */
    public static boolean squarePrimes(IntList lst) {
        // 基本情况：我们已经到达列表末尾
        if (lst == null) {
            return false;
        }

        boolean currElemIsPrime = Primes.isPrime(lst.first);

        if (currElemIsPrime) {
            lst.first *= lst.first;
        }

        boolean restChanged = squarePrimes(lst.rest);
        return currElemIsPrime || restChanged;
    }
}
