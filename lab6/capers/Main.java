package capers;

import java.io.File;

import static capers.Utils.*;

/** 狗狗趣事：Gitlet 前奏。
 * @author TODO
*/
public class Main {
    /**
     * 运行以下三个命令之一：
     * story [text] -- 将“text”加一个换行符追加到 .capers
     *                 目录中的 story 文件。此外，还会打印
     *                 当前故事。
     *
     * dog [name] [breed] [age] -- 使用指定参数持久化创建一只狗；
     *                             还应打印该狗的
     *                             toString()。假定狗的名字
     *                             是唯一的。
     *
     * birthday [name] -- 持久化增加一只狗的年龄，
     *                    并打印庆祝消息。
     *
     * 所有持久化数据都应存储在当前工作目录下的
     * ".capers" 目录中。
     *
     * 推荐结构（你不必遵循）：
     *
     * *你不应手动创建这些内容，
     *  你的程序应创建这些文件夹/文件*
     *
     * .capers/ -- 你的 lab12 文件夹中用于存放所有持久化数据的顶层文件夹
     *    - dogs/ -- 包含狗的所有持久化数据的文件夹
     *    - story -- 包含当前故事的文件
     *
     * @param args 来自命令行的参数
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            Utils.exitWithError("Must have at least one argument");
        }

        CapersRepository.setupPersistence();
        String text;
        switch (args[0]) {
        case "story":
            /* 已经为你处理了这个调用。其余调用与此类似。 */
            validateNumArgs("story", args, 2);
            text = args[1];
            CapersRepository.writeStory(text);
            break;
        case "dog":
            validateNumArgs("dog", args, 4);
            // TODO：创建一只狗
            break;
        case "birthday":
            validateNumArgs("birthday", args, 2);
            // TODO：庆祝这只狗的生日
            break;
        default:
            exitWithError(String.format("Unknown command: %s", args[0]));
        }
        return;
    }

    /**
     * 检查参数数量是否与预期数量一致，
     * 如果不一致则抛出 RuntimeException。
     *
     * @param cmd 正在验证的命令名称
     * @param args 来自命令行的参数数组
     * @param n 预期的参数数量
     */
    public static void validateNumArgs(String cmd, String[] args, int n) {
        if (args.length != n) {
            throw new RuntimeException(
                String.format("Invalid number of arguments for: %s.", cmd));
        }
    }
}
