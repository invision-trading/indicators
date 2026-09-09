package trade.invision.indicators.indicators.movingaverage.simple;

import org.jspecify.annotations.NullMarked;
import org.junit.jupiter.api.Test;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;

import java.time.Instant;
import java.util.List;

import static java.time.Duration.ofMinutes;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static trade.invision.indicators.indicators.bar.Close.close;
import static trade.invision.num.DoubleNum.doubleNum;

@NullMarked
public final class SimpleMovingAverageTest {

    @Test
    public void simpleMovingAverage() {
        assertEquals(doubleNum(1.5), SimpleMovingAverage.simpleMovingAverage(close(new BarSeries(List.of(
                new Bar(Instant.parse("2026-01-01T00:00:00Z"), ofMinutes(1), doubleNum(1), null, null),
                new Bar(Instant.parse("2026-01-01T00:01:00Z"), ofMinutes(1), doubleNum(2), null, null)),
                2)), 2).getValue(1));
    }
}
