package gitlet;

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
 *
 * 请仔细阅读此文件，因为它提供了几个实用函数，
 * 可以为你节省一些时间。
 *
 *  @author P. N. Hilfinger
 */
class Utils {

    /** 以十六进制数表示的完整 SHA-1 UID 的长度。 */
    static final int UID_LENGTH = 40;

    /* SHA-1 哈希值。 */

    /** 返回 VALS 拼接结果的 SHA-1 哈希值；VALS 可以是
     *  字节数组与 String 的任意混合。 */
    static String sha1(Object... vals) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            for (Object val : vals) {
                if (val instanceof byte[]) {
                    md.update((byte[]) val);
                } else if (val instanceof String) {
                    md.update(((String) val).getBytes(StandardCharsets.UTF_8));
                } else {
                    throw new IllegalArgumentException("improper type to sha1");
                }
            }
            Formatter result = new Formatter();
            for (byte b : md.digest()) {
                result.format("%02x", b);
            }
            return result.toString();
        } catch (NoSuchAlgorithmException excp) {
            throw new IllegalArgumentException("System does not support SHA-1");
        }
    }

    /** 返回 VALS 中各字符串拼接结果的 SHA-1 哈希值。 */
    static String sha1(List<Object> vals) {
        return sha1(vals.toArray(new Object[vals.size()]));
    }

    /* 文件删除 */

    /** 如果 FILE 存在且不是目录，则删除它。如果 FILE 被删除，
     *  返回 true，否则返回 false。除非 FILE 所在的目录中还包含
     *  一个名为 .gitlet 的目录，否则拒绝删除 FILE
     *  并抛出 IllegalArgumentException。 */
    static boolean restrictedDelete(File file) {
        if (!(new File(file.getParentFile(), ".gitlet")).isDirectory()) {
            throw new IllegalArgumentException("not .gitlet working directory");
        }
        if (!file.isDirectory()) {
            return file.delete();
        } else {
            return false;
        }
    }

    /** 如果名为 FILE 的文件存在且不是目录，则删除它。
     *  如果 FILE 被删除，返回 true，否则返回 false。除非 FILE 所在的
     *  目录中还包含一个名为 .gitlet 的目录，否则拒绝删除 FILE
     *  并抛出 IllegalArgumentException。 */
    static boolean restrictedDelete(String file) {
        return restrictedDelete(new File(file));
    }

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

    /* 目录 */

    /** 过滤掉普通文件以外的所有内容。 */
    private static final FilenameFilter PLAIN_FILES =
        new FilenameFilter() {
            @Override
            public boolean accept(File dir, String name) {
                return new File(dir, name).isFile();
            }
        };

    /** 以 Java String 的字典序返回目录 DIR 中所有普通文件名的列表。
     *  如果 DIR 不表示目录，则返回 null。 */
    static List<String> plainFilenamesIn(File dir) {
        String[] files = dir.list(PLAIN_FILES);
        if (files == null) {
            return null;
        } else {
            Arrays.sort(files);
            return Arrays.asList(files);
        }
    }

    /** 以 Java String 的字典序返回目录 DIR 中所有普通文件名的列表。
     *  如果 DIR 不表示目录，则返回 null。 */
    static List<String> plainFilenamesIn(String dir) {
        return plainFilenamesIn(new File(dir));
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

    /** 返回一个 GitletException，其消息按照 String.format 方法的方式
     *  由 MSG 和 ARGS 组成。 */
    static GitletException error(String msg, Object... args) {
        return new GitletException(String.format(msg, args));
    }

    /** 打印一条按照 String.format 方法的方式由 MSG 和 ARGS 组成的消息，
     *  随后打印换行符。 */
    static void message(String msg, Object... args) {
        System.out.printf(msg, args);
        System.out.println();
    }
}
