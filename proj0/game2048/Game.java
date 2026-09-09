package game2048;

import static game2048.Side.*;

/** 游玩 2048 游戏所用的输入/输出和 GUI 控制器。
 *  @author P. N. Hilfinger. */
public class Game {

    /** 由 MODEL 表示的游戏的控制器，使用 SOURCE 作为
     *  按键输入和随机 Tile 的来源。 */
    public Game(Model model, InputSource source) {
        _model = model;
        _source = source;
        _playing = true;
    }

    /** 当且仅当尚未收到 Quit 命令时返回 true。 */
    boolean playing() {
        return _playing;
    }

    /** 清空棋盘并进行一局游戏，直到收到退出或
     *  新游戏请求。每当添加方块或倾斜导致棋盘
     *  变化时，更新查看器。 */
    void playGame() {
        _model.clear();
        _model.addTile(getValidNewTile());
        while (_playing) {
            if (!_model.gameOver()) {
                _model.addTile(getValidNewTile());
                _model.notifyObservers();
            }

            boolean moved;
            moved = false;
            while (!moved) {
                String cmnd = _source.getKey();
                switch (cmnd) {
                    case "Quit":
                        _playing = false;
                        return;
                    case "New Game":
                        return;
                    case "Up": case "Down": case "Left": case "Right":
                    case "\u2190": case "\u2191": case "\u2192": case "\u2193":
                        if (!_model.gameOver() && _model.tilt(keyToSide(cmnd))) {
                            _model.notifyObservers(cmnd);
                            moved = true;
                        }
                        break;
                    default:
                        break;
                }

            }
        }
    }

    /** 返回 KEY（"Up"、"Down"、"Left" 或 "Right"）
     *  所指示的方向。 */
    private Side keyToSide(String key) {
        switch (key) {
            case "Up": case "\u2191":
                return NORTH;
            case "Down": case "\u2193":
                return SOUTH;
            case "Left": case "\u2190":
                return WEST;
            case "Right": case "\u2192":
                return EAST;
            default:
                throw new IllegalArgumentException("unknown key designation");
        }
    }

    /** 使用输入源提供的方块输入，直到找到一个能放入当前棋盘的方块，
     *  并返回这个有效方块。假定棋盘上至少有一个
     *  空格子。 */
    private Tile getValidNewTile() {
        while (true) {
            Tile tile = _source.getNewTile(_model.size());
            if (_model.tile(tile.col(), tile.row()) == null) {
                return tile;
            }
        }
    }

    /** 游戏棋盘。 */
    private Model _model;

    /** 来自标准输入的输入源。 */
    private InputSource _source;

    /** 用户仍愿意继续游戏时为 true。 */
    private boolean _playing;

}
