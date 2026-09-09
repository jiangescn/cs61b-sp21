package capers;

import java.io.File;
import static capers.Utils.*;

/** Capers 的仓库。
 * @author TODO
 * Capers 仓库的结构如下：
 *
 * .capers/ -- 你的 lab12 文件夹中用于存放所有持久化数据的顶层文件夹
 *    - dogs/ -- 包含狗的所有持久化数据的文件夹
 *    - story -- 包含当前故事的文件
 *
 * TODO：如果你的实现有所不同，请修改上述结构。
 */
public class CapersRepository {
    /** 当前工作目录。 */
    static final File CWD = new File(System.getProperty("user.dir"));

    /** 主元数据文件夹。 */
    static final File CAPERS_FOLDER = null; // TODO 提示：查看 Utils 中的 `join`
                                            //      函数

    /**
     * 执行实现持久化所需的文件系统操作。
     * （创建所有必要的文件夹或文件）
     * 请记住：推荐结构如下（你不必遵循）：
     *
     * .capers/ -- 你的 lab12 文件夹中用于存放所有持久化数据的顶层文件夹
     *    - dogs/ -- 包含狗的所有持久化数据的文件夹
     *    - story -- 包含当前故事的文件
     */
    public static void setupPersistence() {
        // TODO
    }

    /**
     * 将 args 中的第一个非命令参数追加到
     * .capers 目录下名为 `story` 的文件中。
     * @param text 要追加到故事中的文本 String
     */
    public static void writeStory(String text) {
        // TODO
    }

    /**
     * 使用 args 的前三个非命令参数（姓名、品种、年龄）
     * 创建并持久化保存一只狗。
     * 还会使用 toString() 打印这只狗的信息。
     */
    public static void makeDog(String name, String breed, int age) {
        // TODO
    }

    /**
     * 持久化增加一只狗的年龄，并打印庆祝消息。
     * 还会使用 toString() 打印这只狗的信息。
     * 根据 args 的第一个非命令参数选择要增加年龄的狗。
     * @param name 我们要为其庆祝生日的 Dog 的 String 名称
     */
    public static void celebrateBirthday(String name) {
        // TODO
    }
}
