package IntList;

import static org.junit.Assert.*;
import org.junit.Test;

public class SquarePrimesTest {

    /**
     * 这里有一个针对 isPrime 方法的测试。试着运行它。
     * 它能够通过，但 isPrime 的初始代码实现
     * 是有缺陷的。编写你自己的 JUnit 测试，尝试找出这个错误！
     */
    @Test
    public void testSquarePrimesSimple1() {
        IntList lst = IntList.of(14, 15, 16, 17, 18);
        boolean changed = IntListExercises.squarePrimes(lst);
        assertEquals("14 -> 15 -> 16 -> 289 -> 18", lst.toString());
        assertTrue(changed);
    }

    @Test
    public void testSquarePrimesSimple2()
    {
        IntList lst = IntList.of(1, 2, 3, 4, 5, 6, 7, 8);
        boolean changed = IntListExercises.squarePrimes(lst);
        assertEquals("1 -> 4 -> 9 -> 4 -> 25 -> 6 -> 49 -> 8", lst.toString());
        assertTrue(changed);
    }

    @Test
    public void testSquarePrimesSimple3()
    {
        IntList lst = IntList.of(17, 17);
        boolean changed = IntListExercises.squarePrimes(lst);
        assertEquals("289 -> 289", lst.toString());
        assertTrue(changed);
    }
}
