package game2048;

import java.util.Observer;
import java.util.Observable;

/** 打印 Model 变化的观察者。
 *  @author P. N. Hilfinger
 */
class BoardLogger implements Observer {

    /** 用于分隔每次移动的线。 */
    private static final String LINE = "---------------------";

    @Override
    /** 打印每次移动后的棋盘状态及其变化方式。 */
    public void update(Observable obs, Object arg) {
        Model model = (Model) obs;
        String direction;
        if (arg == null) {
            direction = "Randomly generated tiles placed on board";
        } else {
            direction = String.format("Board tilted %s", arg);
        }
        System.out.printf("%n%s%n%s%s", LINE, direction, model);
    }

}
