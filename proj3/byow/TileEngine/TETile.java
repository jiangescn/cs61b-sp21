package byow.TileEngine;

import java.awt.Color;
import java.util.Arrays;
import java.util.Random;

import edu.princeton.cs.introcs.StdDraw;
import byow.Core.RandomUtils;

/**
 * TETile 对象用于表示世界中的单个方块。方块的二维数组构成一个
 * 棋盘，并可使用 TERenderer 类绘制到屏幕上。
 *
 * 所有 TETile 对象都必须具有字符、文本颜色和背景颜色，以便在绘制到屏幕时表示
 * 该方块。你也可以选择提供一个尺寸合适（16x16）的图像文件路径，
 * 用图像代替 Unicode 表示。如果找不到所提供的图像路径，
 * draw 会退回使用所提供的字符和颜色表示，
 * 因此你可以在自己的计算机上自由使用图像方块。
 *
 * 所提供的 TETile 是不可变的，即它的任何实例变量都不能改变。如果愿意，
 * 你可以把自己的 TETile 类改为可变类。
 */

public class TETile {
    private final char character; // 不要重命名 character，否则自动评分器会失效。
    private final Color textColor;
    private final Color backgroundColor;
    private final String description;
    private final String filepath;

    /**
     * TETile 对象的完整构造函数。
     * @param character 屏幕上显示的字符
     * @param textColor 字符本身的颜色
     * @param backgroundColor 绘制在字符后面的颜色
     * @param description 方块的描述，在 GUI 中将鼠标悬停于方块上时显示
     * @param filepath 此方块所用图像的完整路径。尺寸必须正确（16x16）
     */
    public TETile(char character, Color textColor, Color backgroundColor, String description,
                  String filepath) {
        this.character = character;
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.description = description;
        this.filepath = filepath;
    }

    /**
     * 不带 filepath 的构造函数。在这种情况下 filepath 为 null，因此绘制时
     * 不会尝试绘制图像，而会使用所提供的字符和颜色。
     * @param character 屏幕上显示的字符
     * @param textColor 字符本身的颜色
     * @param backgroundColor 绘制在字符后面的颜色
     * @param description 方块的描述，在 GUI 中将鼠标悬停于方块上时显示
     */
    public TETile(char character, Color textColor, Color backgroundColor, String description) {
        this.character = character;
        this.textColor = textColor;
        this.backgroundColor = backgroundColor;
        this.description = description;
        this.filepath = null;
    }

    /**
     * 创建 TETile t 的副本，但使用给定的 textColor。
     * @param t 要复制的方块
     * @param textColor 方块副本的前景色
     */
    public TETile(TETile t, Color textColor) {
        this(t.character, textColor, t.backgroundColor, t.description, t.filepath);
    }


    /**
     * 将方块绘制到屏幕上的 x, y 位置。如果提供了有效的 filepath，
     * 就把该路径下的图像绘制到屏幕。否则，退回使用
     * 方块的字符和颜色表示。
     *
     * 请注意，所提供的图像尺寸必须正确（16x16）。它不会被
     * 自动调整大小或截断。
     * @param x x 坐标
     * @param y y 坐标
     */
    public void draw(double x, double y) {
        if (filepath != null) {
            try {
                StdDraw.picture(x + 0.5, y + 0.5, filepath);
                return;
            } catch (IllegalArgumentException e) {
                // 因找不到文件而发生异常。在这种情况下静默失败，
                // 直接使用方块的字符和背景颜色。
            }
        }

        StdDraw.setPenColor(backgroundColor);
        StdDraw.filledSquare(x + 0.5, y + 0.5, 0.5);
        StdDraw.setPenColor(textColor);
        StdDraw.text(x + 0.5, y + 0.5, Character.toString(character()));
    }

    /** 方块的字符表示。用于在文本模式下绘制。
     * @return 字符表示
     */
    public char character() {
        return character;
    }

    /**
     * 方块的描述。可用于显示鼠标悬停文本，或
     * 测试两个方块是否表示同一类事物。
     * @return 方块的描述
     */
    public String description() {
        return description;
    }

    /**
     * 创建给定方块的副本，其文本颜色略有不同。新颜色的
     * 红色值与当前红色值之差不超过 dr，
     * 绿色值和蓝色值分别同样受 dg 和 db 限制。
     * @param t 要复制的方块
     * @param dr 红色值的最大差异
     * @param dg 绿色值的最大差异
     * @param db 蓝色值的最大差异
     * @param r 要使用的随机数生成器
     */
    public static TETile colorVariant(TETile t, int dr, int dg, int db, Random r) {
        Color oldColor = t.textColor;
        int newRed = newColorValue(oldColor.getRed(), dr, r);
        int newGreen = newColorValue(oldColor.getGreen(), dg, r);
        int newBlue = newColorValue(oldColor.getBlue(), db, r);

        Color c = new Color(newRed, newGreen, newBlue);

        return new TETile(t, c);
    }

    private static int newColorValue(int v, int dv, Random r) {
        int rawNewValue = v + RandomUtils.uniform(r, -dv, dv + 1);

        // 确保值不会超出 0 到 255 的范围。
        int newValue = Math.min(255, Math.max(0, rawNewValue));
        return newValue;
    }

    /**
     * 将给定的二维数组转换为 String，便于调试。
     * 请注意，使用方块渲染引擎绘制时，y = 0 实际上位于世界底部，
     * 因此此打印方法必须按看似相反的顺序打印
     * （这样第 0 行会最后打印）。
     * @param world 要打印的二维世界
     * @return 世界的字符串表示
     */
    public static String toString(TETile[][] world) {
        int width = world.length;
        int height = world[0].length;
        StringBuilder sb = new StringBuilder();

        for (int y = height - 1; y >= 0; y -= 1) {
            for (int x = 0; x < width; x += 1) {
                if (world[x][y] == null) {
                    throw new IllegalArgumentException("Tile at position x=" + x + ", y=" + y
                            + " is null.");
                }
                sb.append(world[x][y].character());
            }
            sb.append('\n');
        }
        return sb.toString();
    }

    /**
     * 复制给定的二维方块数组。
     * @param tiles 要复制的二维数组
     **/
    public static TETile[][] copyOf(TETile[][] tiles) {
        if (tiles == null) {
            return null;
        }

        TETile[][] copy = new TETile[tiles.length][];

        int i = 0;
        for (TETile[] column : tiles) {
            copy[i] = Arrays.copyOf(column, column.length);
            i += 1;
        }

        return copy;
    }
}
