package timingtest;
import edu.princeton.cs.algs4.Stopwatch;

/**
 * 由 hug 创建。
 */
public class TimeSLList {
    private static void printTimingTable(AList<Integer> Ns, AList<Double> times, AList<Integer> opCounts) {
        System.out.printf("%12s %12s %12s %12s\n", "N", "time (s)", "# ops", "microsec/op");
        System.out.printf("------------------------------------------------------------\n");
        for (int i = 0; i < Ns.size(); i += 1) {
            int N = Ns.get(i);
            double time = times.get(i);
            int opCount = opCounts.get(i);
            double timePerOp = time / opCount * 1e6;
            System.out.printf("%12d %12.2f %12d %12.2f\n", N, time, opCount, timePerOp);
        }
    }

    public static void main(String[] args) {
        timeGetLast();
    }

    public static void timeGetLast() {
        // TODO：在此处编写你的代码
        AList<Integer> Ns = new AList<>();
        AList<Double> times = new AList<>();
        AList<Integer> opCount = new AList<>();

        for (int n = 1000; n <= 128000; n *= 2)
        {
            SLList<Integer> list = new SLList<>();

            for (int i = 0; i < n; i++)
            {
                list.addFirst(i);
            }

            Stopwatch sw = new Stopwatch();

            for (int i = 0; i < 10000; i++)
            {
                list.getLast();
            }

            double timeInSeconds = sw.elapsedTime();

            Ns.addLast(n);
            times.addLast(timeInSeconds);
            opCount.addLast(10000);
        }

        printTimingTable(Ns, times, opCount);
    }

}
