package IntList;

public class Primes {

    /**
     * 如果参数是质数，这个（复杂的）算法返回 true，
     * 否则返回 false。调试时，单步进入此函数可能
     * 不是最好的主意！可以考虑改为单步跳过此函数，
     * 并确认它的返回值合理。
     *
     * 如果你好奇，这个算法使用费马小定理进行
     * 素性测试，并以高概率返回正确答案（因为存在
     * 卡迈克尔数）。如果你看不懂这段话，很好！你本来就不该懂。
     * 此函数的目的是确保你学会抽象掉函数的内部
     * 工作原理，并使用“单步跳过”功能将它作为黑盒进行调试。
     *
     * @source: https://www.geeksforgeeks.org/primality-test-set-2-fermet-method/
     * @param n 一个任意整数
     * @return 当且仅当该整数是质数时为 true
     */
    public static boolean isPrime(int n) {
        // 边界情况
        if (n <= 1 || n == 4) return false;
        if (n <= 3) return true;

        int k = 3; // 尝试 k = 3 次
        while (k > 0)
        {
            // 在 [2..n-2] 中选取一个随机数
            // 上述边界情况确保 n > 4
            int a = 2 + (int)(Math.random() % (n - 4));

            // 费马小定理
            if (power(a, n - 1, n) != 1)
                return false;

            k--;
        }

        return true;
    }

    /**
     * 这是 isPrime 的辅助方法。你可以忽略此方法。
     * 它是一个迭代函数，用于在对数时间内计算 a^n mod p
     *
     * @source: https://www.geeksforgeeks.org/primality-test-set-2-fermet-method/
     */
    static int power(int a, int n, int p)
    {
        // 初始化结果
        int res = 1;

        // 如果 'a' >= p，则更新 'a'
        a = a % p;

        while (n > 0)
        {
            // 如果 n 是奇数，则将结果乘以 'a'
            if ((n & 1) == 1)
                res = (res * a) % p;

            // 此时 n 必须是偶数
            n = n >> 1; // n = n/2
            a = (a * a) % p;
        }
        return res;
    }

    /** 驱动代码 */
    public static void main(String[] args) {
        /* 打印前 20 个质数 */
        int primeCount = 0;
        int x = 2;

        while (primeCount < 20) {
            if (isPrime(x)) {
                System.out.println(x);
                primeCount++;
            }
            x++;
        }
    }
}
