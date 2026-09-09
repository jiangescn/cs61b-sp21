package bstmap;

import java.util.HashMap;
import java.util.TreeMap;
import java.io.IOException;
import java.util.Scanner;

import edu.princeton.cs.algs4.Stopwatch;

/**
 * 对三种不同的集合实现执行计时测试。
 * 对 BSTMap 而言，假定 <K,V> 是 <String, Integer> 对。
 *
 * @author Josh Hug
 * @author Brendan Hu
 */
public class InsertInOrderSpeedTest {
    /**
     * 请求用户输入，并测试三种不同的集合
     * 实现。ARGS 未使用。
     */
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);

        // 从 InsertRandomSpeedTest 借用 waitForPositiveInt(Scanner input)
        InsertRandomSpeedTest i = new InsertRandomSpeedTest();
        System.out.println("This program inserts lexicographically "
                + "increasing Strings into Maps as <String, Integer> pairs.");

        String repeat = "y";
        do {
            System.out.print("\nEnter # strings to insert into the maps: ");
            int N = i.waitForPositiveInt(input);
            timeInOrderMap61B(new ULLMap<>(), N);
            timeInOrderMap61B(new BSTMap<>(), N);
            timeInOrderTreeMap(new TreeMap<>(), N);
            timeInOrderHashMap(new HashMap<>(), N);

            System.out.print("Would you like to try more timed-tests? (y/n): ");
            repeat = input.nextLine();
        } while (!repeat.equalsIgnoreCase("n") && !repeat.equalsIgnoreCase("no"));
        input.close();
    }

    /**
     * 返回按递增顺序将 N 个字符串放入 Map61B 所需的时间。
     * 使用 StringUtils.nextString(String s)
     */
    public static double insertInOrder(Map61B<String, Integer> map61B, int N) {
        Stopwatch sw = new Stopwatch();
        String s = "cat";
        for (int i = 0; i < N; i++) {
            s = StringUtils.nextString(s);
            map61B.put(s, new Integer(i));
        }
        return sw.elapsedTime();
    }

    /**
     * 返回按递增顺序将 N 个字符串放入 TreeMap 所需的时间。
     */
    public static double insertInOrder(TreeMap<String, Integer> ts, int N) {
        Stopwatch sw = new Stopwatch();
        String s = "cat";
        for (int i = 0; i < N; i++) {
            s = StringUtils.nextString(s);
            ts.put(s, new Integer(i));
        }
        return sw.elapsedTime();
    }

    public static double insertInOrder(HashMap<String, Integer> ts, int N) {
        Stopwatch sw = new Stopwatch();
        String s = "cat";
        for (int i = 0; i < N; i++) {
            s = StringUtils.nextString(s);
            ts.put(s, new Integer(i));
        }
        return sw.elapsedTime();
    }

    /**
     * 尝试将 N 个长度为 L 的有序字符串插入 map，
     * 打印 N 次插入调用所用的时间；否则
     * 打印一条友好的错误消息
     */
    public static void timeInOrderMap61B(Map61B<String, Integer> map, int N) {
        try {
            double mapTime = insertInOrder(map, N);
            System.out.printf(map.getClass() + ": %.2f sec\n", mapTime);
        } catch (StackOverflowError e) {
            printInfoOnStackOverflow(N);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    /**
     * 尝试将 N 个长度为 L 的有序字符串插入 TreeMap，
     * 打印 N 次插入调用所用的时间；否则
     * 打印一条友好的错误消息
     */
    public static void timeInOrderTreeMap(TreeMap<String, Integer> treeMap, int N) {
        try {
            double javaTime = insertInOrder(treeMap, N);
            System.out.printf("Java's Built-in TreeMap: %.2f sec\n", javaTime);
        } catch (StackOverflowError e) {
            printInfoOnStackOverflow(N);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    /**
     * 尝试将 N 个长度为 L 的有序字符串插入 HashMap，
     * 打印 N 次插入调用所用的时间；否则
     * 打印一条友好的错误消息
     */
    public static void timeInOrderHashMap(HashMap<String, Integer> hashMap, int N) {
        try {
            double javaTime = insertInOrder(hashMap, N);
            System.out.printf("Java's Built-in HashMap: %.2f sec\n", javaTime);
        } catch (StackOverflowError e) {
            printInfoOnStackOverflow(N);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    /* ---------------------- 私有方法 ---------------------- */

    /**
     * 在捕获 StackOverflowError 后调用
     * 打印错误以及对应的 N 和 L
     */
    private static void printInfoOnStackOverflow(int N) {
        System.out.println("--Stack Overflow -- couldn't add "
                + N + " strings.");
    }

}
