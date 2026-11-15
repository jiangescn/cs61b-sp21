package timingtest;
import com.sun.tools.corba.se.idl.InterfaceGen;
import edu.princeton.cs.algs4.Stopwatch;

/**
 * 由 hug 创建。
 */
public class TimeAList {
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
        timeAListConstruction();
    }

    public static void timeAListConstruction() {
        // TODO：在此处编写你的代码
        AList<Integer> Ns = new AList<>();
        AList<Double> times = new AList<>();
        AList<Integer> opCount = new AList<>();

        for (int n = 1000; n <= 128000; n *= 2)
        {
            AList<Integer> list = new AList<>();

            Stopwatch sw = new Stopwatch();

            for (int i = 1; i <= n; i++)
            {
                list.addLast(i);
            }
            double timeInSeconds = sw.elapsedTime();

            Ns.addLast(n);
            times.addLast(timeInSeconds);
            opCount.addLast(n);
        }
        printTimingTable(Ns, times, opCount);
    }
}
