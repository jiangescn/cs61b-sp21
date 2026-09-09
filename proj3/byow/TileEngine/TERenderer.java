package byow.TileEngine;

import edu.princeton.cs.introcs.StdDraw;

import java.awt.Color;
import java.awt.Font;

/**
 * 用于渲染方块的实用类。你不需要修改此文件。当然也可以修改，
 * 但要小心。除非你正尝试实现屏幕滚动、跟踪角色之类的高级功能，
 * 否则我们强烈建议先让其他所有内容正常工作，
 * 再改动此渲染器。
 */
public class TERenderer {
    private static final int TILE_SIZE = 16;
    private int width;
    private int height;
    private int xOffset;
    private int yOffset;

    /**
     * 功能与另一个初始化方法相同。唯一的区别是 xOff 和 yOff 参数会改变
     * renderFrame 方法开始绘制的位置。例如，如果选择 w = 60、h = 30、
     * xOff = 3、yOff = 4，然后使用 TETile[50][25] 数组调用 renderFrame，
     * 渲染器会在左侧留出 3 个空方块、右侧留出 7 个空方块、
     * 底部留出 4 个空方块、顶部留出 1 个空方块。
     * @param w 以方块数表示的窗口宽度
     * @param h 以方块数表示的窗口高度
     */
    public void initialize(int w, int h, int xOff, int yOff) {
        this.width = w;
        this.height = h;
        this.xOffset = xOff;
        this.yOffset = yOff;
        StdDraw.setCanvasSize(width * TILE_SIZE, height * TILE_SIZE);
        Font font = new Font("Monaco", Font.BOLD, TILE_SIZE - 2);
        StdDraw.setFont(font);      
        StdDraw.setXscale(0, width);
        StdDraw.setYscale(0, height);

        StdDraw.clear(new Color(0, 0, 0));

        StdDraw.enableDoubleBuffering();
        StdDraw.show();
    }

    /**
     * 初始化 StdDraw 参数并启动 StdDraw 窗口。w 和 h 是以方块数表示的
     * 世界宽度和高度。如果传给 renderFrame 的 TETile[][] 数组小于该大小，
     * 窗口右边缘和上边缘会留下额外空白。例如，如果选择 w = 60、h = 30，
     * 此方法将创建宽 60 个方块、高 30 个方块的窗口。随后若使用
     * TETile[50][25] 数组调用 renderFrame，它会在右侧留出 10 个空方块，
     * 在顶部留出 5 个空方块。如果希望改为在左侧或底部留出额外空间，
     * 请使用另一个初始化方法。
     * @param w 以方块数表示的窗口宽度
     * @param h 以方块数表示的窗口高度
     */
    public void initialize(int w, int h) {
        initialize(w, h, 0, 0);
    }

    /**
     * 接受一个 TETile 对象的二维数组，并从 xOffset 和 yOffset 开始
     * 将该二维数组渲染到屏幕。
     *
     * 如果数组是 NxM 数组，则各位置显示的元素如下，
     * 单位为方块。
     *
     *              位置        xOffset |xOffset+1|xOffset+2| .... |xOffset+world.length
     *                     
     * startY+world[0].length   [0][M-1] | [1][M-1] | [2][M-1] | .... | [N-1][M-1]
     *                    ...    ......  |  ......  |  ......  | .... | ......
     *               startY+2    [0][2]  |  [1][2]  |  [2][2]  | .... | [N-1][2]
     *               startY+1    [0][1]  |  [1][1]  |  [2][1]  | .... | [N-1][1]
     *                 startY    [0][0]  |  [1][0]  |  [2][0]  | .... | [N-1][0]
     *
     * 通过改变 xOffset、yOffset 和初始化时的屏幕大小，可以在不同位置
     * 留出空白，为 GUI 等其他信息腾出空间。
     * 此方法假定 xScale 和 yScale 已设置为：x 的最大值是以方块数表示的
     * 屏幕宽度，y 的最大值是以方块数表示的
     * 屏幕高度。
     * @param world 要渲染的二维 TETile[][] 数组
     */
    public void renderFrame(TETile[][] world) {
        int numXTiles = world.length;
        int numYTiles = world[0].length;
        StdDraw.clear(new Color(0, 0, 0));
        for (int x = 0; x < numXTiles; x += 1) {
            for (int y = 0; y < numYTiles; y += 1) {
                if (world[x][y] == null) {
                    throw new IllegalArgumentException("Tile at position x=" + x + ", y=" + y
                            + " is null.");
                }
                world[x][y].draw(x + xOffset, y + yOffset);
            }
        }
        StdDraw.show();
    }
}
