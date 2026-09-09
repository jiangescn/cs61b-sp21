package gh2;
import edu.princeton.cs.algs4.StdAudio;
import edu.princeton.cs.algs4.StdDraw;

/**
 * 使用合成器包模拟吉他弦拨动声音的客户端
 */
public class GuitarHeroLite {
    public static final double CONCERT_A = 440.0;
    public static final double CONCERT_C = CONCERT_A * Math.pow(2, 3.0 / 12.0);

    public static void main(String[] args) {
        /* 创建两根吉他弦，分别对应音乐会音高 A 和 C */
        GuitarString stringA = new GuitarString(CONCERT_A);
        GuitarString stringC = new GuitarString(CONCERT_C);

        while (true) {

            /* 检查用户是否按下按键；若是，则进行处理 */
            if (StdDraw.hasNextKeyTyped()) {
                char key = StdDraw.nextKeyTyped();
                if (key == 'a') {
                    stringA.pluck();
                } else if (key == 'c') {
                    stringC.pluck();
                }
            }

            /* 计算样本的叠加 */
            double sample = stringA.sample() + stringC.sample();

            /* 使用标准音频播放样本 */
            StdAudio.play(sample);

            /* 将每根吉他弦的模拟向前推进一步 */
            stringA.tic();
            stringC.tic();
        }
    }
}

