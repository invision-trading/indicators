package trade.invision.indicators.series;

import org.jspecify.annotations.NullMarked;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

@NullMarked
public final class SeriesTest {

    @Test
    public void getEmptySeriesHasNoReadableIndex() {
        final var series = new Series<String>(2);
        assertThrows(IndexOutOfBoundsException.class, series::getFirst);
        assertThrows(IndexOutOfBoundsException.class, series::getLast);
        assertThrows(IndexOutOfBoundsException.class, () -> series.get(0));
    }

    @Test
    public void getEvictedIndicesClampToTheFirstRetainedValue() {
        final var series = new Series<>(List.of("a", "b"), 2);
        series.add("c");
        assertEquals(1, series.getStartIndex());
        assertEquals("b", series.get(0));
        assertEquals("b", series.get(Long.MIN_VALUE));
        assertEquals("b", series.get(1));
        assertEquals("c", series.get(2));
    }

    @Test
    public void getFutureIndicesCannotWrapIntoTheRetainedWindow() {
        final var series = new Series<>(List.of("a", "b"), 2);
        series.add("c");
        assertThrows(IndexOutOfBoundsException.class, () -> series.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> series.get((1L << 32) + 1));
    }

    @Test
    public void getReplacingTheLastValueKeepsTheWindowInPlace() {
        final var series = new Series<>(List.of("a", "b"), 2);
        series.replaceLast("c");
        assertEquals(List.of("a", "c"), series.getListView());
        assertEquals(0, series.getStartIndex());
        assertEquals(1, series.getEndIndex());
        assertEquals(1, series.getAddCallCount());
    }
}
