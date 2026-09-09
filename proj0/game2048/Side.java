package game2048;

/** 棋盘四个方向的符号名称。
 *  @author P. N. Hilfinger */
public enum Side {
    /** 下面每个符号方向 D 的参数（COL0、ROW0、DCOL 和 DROW）
     *  应按如下方式解释：
     *     棋盘的标准方向以棋盘顶部为 NORTH，
     *     行和列（见 Model）从左下角开始
     *     编号。设想调整棋盘方向，使棋盘的 D 侧
     *     离你最远。此时：
     *        * (COL0*s, ROW0*s) 是调整方向后棋盘左下角的
     *          标准坐标（其中 s 是
     *          棋盘大小）；并且
     *        * 如果 (c, r) 是调整方向后棋盘上某个格子的
     *          标准坐标，那么 (c+DCOL, r+DROW)
     *          就是调整方向后棋盘中紧邻其上方格子的
     *          标准坐标。
     *  这样大费周章的思路在于：通过使用下面的 col() 和 row()
     *  方法把调整后的坐标转换为标准坐标，
     *  就可以使用完全相同的代码来计算棋盘向任意特定方向
     *  倾斜后的结果。 */

    NORTH(0, 0, 0, 1), EAST(0, 1, 1, 0), SOUTH(1, 1, 0, -1),
    WEST(1, 0, -1, 0);

    /** 从棋盘任意格子沿 (DCOL, DROW) 方向所指的 Side。
     *  这里，“方向 (DCOL, DROW)”表示沿此 Side 的方向移动一格，
     *  会使行增加 DROW、列增加 DCOL。当面向此 Side 坐在棋盘前时，
     *  (COL0, ROW0) 是左下角格子的列和行。 */
    Side(int col0, int row0, int dcol, int drow) {
        this.row0 = row0;
        this.col0 = col0;
        this.drow = drow;
        this.dcol = dcol;
    }

    /** 返回与 S 相反的方向。 */
    static Side opposite(Side s) {
        if (s == NORTH) {
            return SOUTH;
        } else if (s == SOUTH) {
            return NORTH;
        } else if (s == EAST) {
            return WEST;
        } else {
            return EAST;
        }
    }

    /** 对大小为 SIZE、以此 Side 朝上的棋盘，
     *  返回格子 (C, R) 的标准列号。 */
    public int col(int c, int r, int size) {
        return col0 * (size - 1) + c * drow + r * dcol;
    }

    /** 对大小为 SIZE、以此 Side 朝上的棋盘，
     *  返回格子 (C, R) 的标准行号。 */
    public int row(int c, int r, int size) {
        return row0 * (size - 1) - c * dcol + r * drow;
    }

    /** 描述此 Side 的参数，如此类开头的注释所述。 */
    private int row0, col0, drow, dcol;

};
