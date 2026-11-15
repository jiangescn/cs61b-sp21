package randomizedtest;

import edu.princeton.cs.algs4.StdRandom;
import org.junit.Test;
import timingtest.AList;

import static org.junit.Assert.*;

/**
 * 由 hug 创建。
 */
public class TestBuggyAList {
  // 在此处编写你的测试
    @Test
    public void testThreeAddThreeRemove()
    {
        AListNoResizing<Integer> correct = new AListNoResizing<>();
        BuggyAList<Integer> buggy = new BuggyAList<>();

        correct.addLast(4);
        buggy.addLast(4);

        correct.addLast(5);
        buggy.addLast(5);

        correct.addLast(6);
        buggy.addLast(6);

        assertEquals(correct.removeLast(), buggy.removeLast());
        assertEquals(correct.removeLast(), buggy.removeLast());
        assertEquals(correct.removeLast(), buggy.removeLast());
    }

    @Test
    public void randomizedTest() {
        AListNoResizing<Integer> correct = new AListNoResizing<>();
        BuggyAList<Integer> buggy = new BuggyAList<>();

        for (int i = 0; i < 500; i++) {
            int operation = StdRandom.uniform(0, 4);

            if (operation == 0)
            {
                int value = StdRandom.uniform(0, 100);
                correct.addLast(value);
                buggy.addLast(value);
            }
            else if (operation == 1)
            {
                assertEquals(correct.size(), buggy.size());
            }
            else if (operation == 2 && correct.size() > 0)
            {
                assertEquals(correct.getLast(), buggy.getLast());
            }
            else if (operation == 3 && correct.size() > 0)
            {
                assertEquals(correct.removeLast(), buggy.removeLast());
            }
        }
    }
}
