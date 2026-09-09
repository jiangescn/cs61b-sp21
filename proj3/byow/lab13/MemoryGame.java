package byow.lab13;

import byow.Core.RandomUtils;
import edu.princeton.cs.introcs.StdDraw;

import java.awt.Color;
import java.awt.Font;
import java.util.Random;

public class MemoryGame {
    /** 此游戏窗口的宽度。 */
    private int width;
    /** 此游戏窗口的高度。 */
    private int height;
    /** 用户当前所在的回合。 */
    private int round;
    /** 用于随机生成 String 的 Random 对象。 */
    private Random rand;
    /** 游戏是否结束。 */
    private boolean gameOver;
    /** 当前是否轮到玩家。用于规范的最后一节
     * “友好的 UI”。 */
    private boolean playerTurn;
    /** 用于生成随机 String 的字符。 */
    private static final char[] CHARACTERS = "abcdefghijklmnopqrstuvwxyz".toCharArray();
    /** 鼓励性短语。用于规范的最后一节“友好的 UI”。 */
    private static final String[] ENCOURAGEMENT = {"You can do this!", "I believe in you!",
                                                   "You got this!", "You're a star!", "Go Bears!",
                                                   "Too easy for you!", "Wow, so impressive!"};

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Please enter a seed");
            return;
        }

        long seed = Long.parseLong(args[0]);
        MemoryGame game = new MemoryGame(40, 40, seed);
        game.startGame();
    }

    public MemoryGame(int width, int height, long seed) {
        /* 设置 StdDraw，使其画布具有 width × height 个 16 × 16 的方格
         * 同时设置坐标比例，使左上角为 (0,0)，右下角为 (width, height)
         */
        this.width = width;
        this.height = height;
        StdDraw.setCanvasSize(this.width * 16, this.height * 16);
        Font font = new Font("Monaco", Font.BOLD, 30);
        StdDraw.setFont(font);
        StdDraw.setXscale(0, this.width);
        StdDraw.setYscale(0, this.height);
        StdDraw.clear(Color.BLACK);
        StdDraw.enableDoubleBuffering();

        // TODO：初始化随机数生成器
    }

    public String generateRandomString(int n) {
        // TODO：生成长度为 n 的随机字母字符串
        return null;
    }

    public void drawFrame(String s) {
        // TODO：获取字符串并将其显示在屏幕中央
        // TODO：如果游戏尚未结束，在屏幕顶部显示相关游戏信息
    }

    public void flashSequence(String letters) {
        // TODO：逐个显示 letters 中的字符，确保每两个字符之间清空屏幕
    }

    public String solicitNCharsInput(int n) {
        // TODO：读取玩家输入的 n 个字母
        return null;
    }

    public void startGame() {
        // TODO：在游戏开始前设置所有相关变量

        // TODO：建立引擎循环
    }

}
