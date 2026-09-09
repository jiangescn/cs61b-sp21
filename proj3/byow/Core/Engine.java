package byow.Core;

import byow.TileEngine.TERenderer;
import byow.TileEngine.TETile;

public class Engine {
    TERenderer ter = new TERenderer();
    /* 可以随意更改宽度和高度。 */
    public static final int WIDTH = 80;
    public static final int HEIGHT = 30;

    /**
     * 用于探索新世界的方法。此方法应处理所有输入，
     * 包括来自主菜单的输入。
     */
    public void interactWithKeyboard() {
    }

    /**
     * 用于自动评分和测试代码的方法。输入字符串将是一系列
     * 字符（例如 "n123sswwdasdassadwas"、"n123sss:q"、"lwww"）。引擎的行为
     * 应与用户使用 interactWithKeyboard 将这些字符输入引擎时
     * 完全相同。
     *
     * 回想一下，以 ":q" 结尾的字符串应使游戏退出并保存。例如，
     * 如果执行 interactWithInputString("n123sss:q")，我们期望游戏先运行前
     * 7 条命令（n123sss），然后退出并保存。如果接着执行
     * interactWithInputString("l")，就应回到完全相同的状态。
     *
     * 换句话说，以下两个调用：
     *   - interactWithInputString("n123sss:q")
     *   - interactWithInputString("lww")
     *
     * 应产生与下面调用完全相同的世界状态：
     *   - interactWithInputString("n123sssww")
     *
     * @param input 要传给程序的输入字符串
     * @return 表示世界状态的二维 TETile[][]
     */
    public TETile[][] interactWithInputString(String input) {
        // TODO：补全此方法，使其使用作为参数传入的输入运行引擎，
        // 并返回世界的二维方块表示；如果把相同输入提供给
        // interactWithKeyboard()，这就是本应绘制出的
        // 世界。
        //
        // 关于如何编写适用于多种不同输入类型的简洁接口，
        // 请参阅 proj3.byow.InputDemo 中的演示。

        TETile[][] finalWorldFrame = null;
        return finalWorldFrame;
    }
}
