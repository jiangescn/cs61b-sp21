package gitlet;

import java.io.File;
import static gitlet.Utils.*;

// TODO：在此处添加你需要的所有 import

/** 表示一个 gitlet 仓库。
 *  TODO：最好在此处从高层次说明此类还会
 *  完成哪些工作。
 *
 *  @author TODO
 */
public class Repository {
    /**
     * TODO：在此处添加实例变量。
     *
     * 在此处列出 Repository 类的所有实例变量，并在每个变量上方添加有用的
     * 注释，说明该变量表示什么以及如何
     * 使用该变量。我们已经为你提供了两个示例。
     */

    /** 当前工作目录。 */
    public static final File CWD = new File(System.getProperty("user.dir"));
    /** .gitlet 目录。 */
    public static final File GITLET_DIR = join(CWD, ".gitlet");

    /* TODO：补全此类的其余部分。 */
}
