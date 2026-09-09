package gh2;

// TODO：准备开始此部分后，取消下面这条 import 的注释
// import deque.Deque;
// TODO：可能还需要更多 import

// 注意：在你完成 Deque 实现之前，此文件无法编译
public class GuitarString {
    /** 常量。不要修改。如果你好奇，关键字 final 表示这些值
     * 在运行时不能更改。我们会在周五的课上讨论这一点以及
     * 其他主题。 */
    private static final int SR = 44100;      // 采样率
    private static final double DECAY = .996; // 能量衰减因子

    /* 用于存储声音数据的缓冲区。 */
    // TODO：准备开始此部分后，取消下一行的注释
    // private Deque<Double> buffer;

    /* 创建具有给定频率的吉他弦。 */
    public GuitarString(double frequency) {
        // TODO：创建容量 = SR / frequency 的缓冲区。你需要将
        //       此除法运算的结果转换为 int。为了提高精度，
        //       请在转换前使用 Math.round() 函数。
        //       最初应使用零填满缓冲区数组。
    }


    /* 用白噪声替换缓冲区，以拨动吉他弦。 */
    public void pluck() {
        // TODO：将 buffer 中的所有内容出队，并替换为 -0.5 到 0.5
        //       之间的随机数。你可以用下面的方法得到这样的数：
        //       double r = Math.random() - 0.5;
        //
        //       确保各个随机数彼此不同。这并不意味着你需要检查这些数
        //       是否彼此不同，而是说你应反复调用
        //       Math.random() - 0.5，为每个数组索引生成新的随机数。
    }

    /* 执行一次 Karplus-Strong 算法迭代，
     * 将模拟向前推进一个时间步。
     */
    public void tic() {
        // TODO：将前端样本出队，并将一个新样本入队；新样本是
        //       两个样本平均值乘以 DECAY 因子所得的值。
        //       **不要调用 StdAudio.play()。**
    }

    /* 返回缓冲区前端的 double。 */
    public double sample() {
        // TODO：返回正确的内容。
        return 0;
    }
}
    // TODO：完成后删除所有含 TODO 的注释。
