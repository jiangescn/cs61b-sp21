package game2048;

/** 表示 2048 棋盘上带数字方块的图像。
 *  @author P. N. Hilfinger.
 */
public class Tile {

    /** 位于 (ROW, COL)、数值为 VALUE 的新方块。此
     *  构造函数是私有的，因此所有方块都由
     *  工厂方法 create、move 和 merge 创建。 */
    private Tile(int value, int col, int row) {
        this.value = value;
        this.row = row;
        this.col = col;
        this.next = null;
    }

    /** 返回我当前所在的行。 */
    public int row() {
        return row;
    }

    /** 返回我当前所在的列。 */
    public int col() {
        return col;
    }

    /** 返回提供给我的构造函数的值。 */
    public int value() {
        return value;
    }

    /** 返回我的下一个状态。在我被移动或合并之前，
     *  我自己的后继就是我自己。 */
    public Tile next() {
        return next == null ? this : next;
    }

    /** 返回位于 (ROW, COL)、数值为 VALUE 的新方块。 */
    public static Tile create(int value, int col, int row) {
        return new Tile(value, col, row);
    }

    /** 返回将我移动到 (COL, ROW) 的结果。 */
    public Tile move(int col, int row) {
        Tile result = new Tile(value, col, row);
        next = result;
        return result;
    }

    /** 返回移动到 (COL, ROW) 后将 OTHERTILE 与我合并的结果。 */
    public Tile merge(int col, int row, Tile otherTile) {
        assert value == otherTile.value();
        next = otherTile.next = new Tile(2 * value, col, row);
        return next;
    }

    /** 返回我与后继方块之间相隔的行数或列数
     *  （如果我没有后继，则为 0）。 */
    public int distToNext() {
        if (next == null) {
            return 0;
        } else {
            return Math.max(Math.abs(row - next.row()),
                            Math.abs(col - next.col()));
        }
    }

    @Override
    public String toString() {
        return String.format("%d@(%d, %d)", value(), col(), row());
    }

    /** 我的数值。 */
    private final int value;

    /** 我上一次在棋盘上的位置。 */
    private final int row, col;

    /** 后继方块：我移动到或合并到的方块。 */
    private Tile next;
}
