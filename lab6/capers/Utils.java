package capers;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Formatter;
import java.util.List;


/** 各类实用工具。
 *  @author P. N. Hilfinger
 */
class Utils {

    /* 读取和写入文件内容 */

    /** 以字节数组形式返回 FILE 的全部内容。FILE 必须
     *  是普通文件。出现问题时抛出
     *  IllegalArgumentException。 */
    static byte[] readContents(File file) {
        if (!file.isFile()) {
            throw new IllegalArgumentException("must be a normal file");
        }
        try {
            return Files.readAllBytes(file.toPath());
        } catch (IOException excp) {
            throw new IllegalArgumentException(excp.getMessage());
        }
    }

    /** 以 String 形式返回 FILE 的全部内容。FILE 必须
     *  是普通文件。出现问题时抛出
     *  IllegalArgumentException。 */
    static String readContentsAsString(File file) {
        return new String(readContents(file), StandardCharsets.UTF_8);
    }

    /** 将 CONTENTS 中各项的字节拼接结果写入 FILE，
     *  根据需要创建或覆盖该文件。CONTENTS 中的每个对象可以是
     *  String 或字节数组。出现问题时抛出
     *  IllegalArgumentException。 */
    static void writeContents(File file, Object... contents) {
        try {
            if (file.isDirectory()) {
                throw
                        new IllegalArgumentException("cannot overwrite directory");
            }
            BufferedOutputStream str =
                    new BufferedOutputStream(Files.newOutputStream(file.toPath()));
            for (Object obj : contents) {
                if (obj instanceof byte[]) {
                    str.write((byte[]) obj);
                } else {
                    str.write(((String) obj).getBytes(StandardCharsets.UTF_8));
                }
            }
            str.close();
        } catch (IOException | ClassCastException excp) {
            throw new IllegalArgumentException(excp.getMessage());
        }
    }

    /** 返回从 FILE 中读取的 T 类型对象，并将其转换为 EXPECTEDCLASS。
     *  出现问题时抛出 IllegalArgumentException。 */
    static <T extends Serializable> T readObject(File file,
                                                 Class<T> expectedClass) {
        try {
            ObjectInputStream in =
                    new ObjectInputStream(new FileInputStream(file));
            T result = expectedClass.cast(in.readObject());
            in.close();
            return result;
        } catch (IOException | ClassCastException
                | ClassNotFoundException excp) {
            throw new IllegalArgumentException(excp.getMessage());
        }
    }

    /** 将 OBJ 写入 FILE。 */
    static void writeObject(File file, Serializable obj) {
        writeContents(file, serialize(obj));
    }


    /* 其他文件实用工具 */

    /** 返回将 FIRST 与 OTHERS 拼接而成的 File 路径表示，
     *  类似于 {@link java.nio.file.Paths.#get(String, String[])}
     *  方法。 */
    static File join(String first, String... others) {
        return Paths.get(first, others).toFile();
    }

    /** 返回将 FIRST 与 OTHERS 拼接而成的 File 路径表示，
     *  类似于 {@link java.nio.file.Paths.#get(String, String[])}
     *  方法。 */
    static File join(File first, String... others) {
        return Paths.get(first.getPath(), others).toFile();
    }


    /* 序列化实用工具 */

    /** 返回包含 OBJ 序列化内容的字节数组。 */
    static byte[] serialize(Serializable obj) {
        try {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            ObjectOutputStream objectStream = new ObjectOutputStream(stream);
            objectStream.writeObject(obj);
            objectStream.close();
            return stream.toByteArray();
        } catch (IOException excp) {
            throw error("Internal error serializing commit.");
        }
    }



    /* 消息和错误报告 */

    /**
     * 打印 MESSAGE，并以错误代码 -1 退出。
     * 注意：
     *     Gitlet 中的报错/退出代码功能有所不同，
     *     因此请勿以此作为参考。
     *     更多信息请参阅规范。
     * @param message 要打印的消息
     */
    public static void exitWithError(String message) {
        if (message != null && !message.equals("")) {
            System.out.println(message);
        }
        System.exit(-1);
    }

    /** 返回一个 RuntimeException，其消息按照 String.format 方法的方式
     *  由 MSG 和 ARGS 组成。 */
    static RuntimeException error(String msg, Object... args) {
        return new RuntimeException(String.format(msg, args));
    }

}
