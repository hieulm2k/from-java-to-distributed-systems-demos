package test.java.blog.concurrency;

import org.junit.jupiter.api.Test;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.assertEquals;

class Demo02RaceConditionTest {
    @Test void synchronizedAndAtomicCountersReachExpectedValue() throws Exception {
        int expected = 4_000;
        var safe = new Demo02RaceCondition.SynchronizedCounter();
        var atomic = new AtomicInteger();
        assertEquals(expected, Demo02RaceCondition.run(safe::increment, safe::value, 4, 1_000));
        assertEquals(expected, Demo02RaceCondition.run(atomic::incrementAndGet, atomic::get, 4, 1_000));
    }
}
