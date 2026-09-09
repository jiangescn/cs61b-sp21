package byow.Core;

/** 这是程序的主入口点。此类只负责解析命令行输入，
 *  随后让 byow.Core.Engine 类在键盘模式或输入字符串模式下
 *  接管程序。
 */
public class Main {
    public static void main(String[] args) {
        if (args.length > 2) {
            System.out.println("Can only have two arguments - the flag and input string");
            System.exit(0);
        } else if (args.length == 2 && args[0].equals("-s")) {
            Engine engine = new Engine();
            engine.interactWithInputString(args[1]);
            System.out.println(engine.toString());
        // 暂时不要修改这些行 ;)
        } else if (args.length == 2 && args[0].equals("-p")) { System.out.println("Coming soon."); } 
        // 暂时不要修改这些行 ;)
        else {
            Engine engine = new Engine();
            engine.interactWithKeyboard();
        }
    }
}
