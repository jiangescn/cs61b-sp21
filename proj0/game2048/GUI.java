package game2048;

import ucb.gui2.TopLevel;
import ucb.gui2.LayoutSpec;

import java.util.Observable;
import java.util.Observer;

import java.util.concurrent.ArrayBlockingQueue;

import java.awt.event.KeyEvent;


/** 2048 棋盘和按钮的 GUI 控制器。
 *  @author P. N. Hilfinger
 */
class GUI extends TopLevel implements Observer {

    /** 棋盘的最小像素尺寸。 */
    private static final int MIN_SIZE = 500;

    /** 一个具有给定 TITLE、提供 MODEL 视图的新窗口。 */
    GUI(String title, Model model) {
        super(title, true);
        addMenuButton("Game->New", this::newGame);
        addMenuButton("Game->Quit", this::quit);

        addLabel("", "Score", new LayoutSpec("y", 1));

        _model = model;
        _model.addObserver(this);

        _widget = new BoardWidget(model.size());
        add(_widget,
            new LayoutSpec("y", 0,
                           "height", "REMAINDER",
                           "width", "REMAINDER"));

        _widget.requestFocusInWindow();
        _widget.setKeyHandler("keypress", this::keyPressed);
        setPreferredFocus(_widget);
        setScore(0, 0);
    }

    /** 对单击 "Quit" 按钮的响应。 */
    public void quit(String dummy) {
        _pendingKeys.offer("Quit");
        _widget.requestFocusInWindow();
    }

    /** 对单击 "New Game" 按钮的响应。 */
    public void newGame(String dummy) {
        _pendingKeys.offer("New Game");
        _widget.requestFocusInWindow();
    }

    /** 通过将按键加入待处理按键队列，
     *  响应用户按下按键 E。*/
    public void keyPressed(String unused, KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                _pendingKeys.offer("Up");
                break;
            case KeyEvent.VK_DOWN:
                _pendingKeys.offer("Down");
                break;
            case KeyEvent.VK_LEFT:
                _pendingKeys.offer("Left");
                break;
            case KeyEvent.VK_RIGHT:
                _pendingKeys.offer("Right");
                break;
            default:
                _pendingKeys.offer(e.getKeyText(e.getKeyCode()));
                break;
        }
    }

    /** 返回下一个待处理事件，必要时等待该事件。
     *  普通按键操作以所按字符的键码
     *  报告。此外，单击菜单按钮会产生
     *  "Quit" 或 "New Game" 消息。 */
    String readKey() {
        try {
            return _pendingKeys.take();
        } catch (InterruptedException excp) {
            throw new Error("unexpected interrupt");
        }
    }

    /** 将当前显示的分数设为 SCORE，并将当前
     *  最高分设为 MAXSCORE。 */
    public void setScore(int score, int maxScore) {
        setLabel("Score", String.format("Score: %6d / Max score: %6d",
                                        score, maxScore));
    }

    /** 调用模型的 notifyObservers 方法时，模型会通知我它已发生变化，
     *  因为我的构造函数已将我注册为该模型的
     *  Observer。 */
    @Override
    public void update(Observable model, Object arg) {
        _widget.update(_model);
        setScore(_model.score(), _model.maxScore());
    }

    /** 棋盘控件。 */
    private BoardWidget _widget;
    /** 正在查看的游戏模型。 */
    private Model _model;

    /** 待处理按键操作的队列。 */
    private ArrayBlockingQueue<String> _pendingKeys =
        new ArrayBlockingQueue<>(5);

}
