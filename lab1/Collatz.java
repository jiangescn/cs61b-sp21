/** 打印从给定数字开始的考拉兹序列的类。
 *  @author 在此处填写你的姓名
 */
public class Collatz {

    /** nextNumber 的有缺陷实现！ */
    public static int nextNumber(int n) {
        if(n == 1) return 1;
        if(n % 2 == 0)
        {
            return n / 2;
        }
        else
        {
            return n * 3 + 1;
        }
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.print(n + " ");
        while (n != 1) {
            n = nextNumber(n);
            System.out.print(n + " ");
        }
        System.out.println();
    }
}

