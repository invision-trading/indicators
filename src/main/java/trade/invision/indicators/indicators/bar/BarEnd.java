package trade.invision.indicators.indicators.bar;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;

import java.time.Instant;

/**
 * {@link BarEnd} is an {@link Instant} {@link Indicator} to provide {@link Bar#getEnd()}.
 *
 * @see <a href="https://www.investopedia.com/terms/c/candlestick.asp">Investopedia</a>
 */
@NullMarked
public class BarEnd extends CachelessIndicator<Instant> {

    /**
     * Gets a {@link BarEnd}.
     *
     * @param barSeries the {@link BarSeries}
     */
    public static BarEnd barEnd(final BarSeries barSeries) {
        return new BarEnd(barSeries);
    }

    private final BarSeries barSeries;

    protected BarEnd(final BarSeries barSeries) {
        super(barSeries, 0);
        this.barSeries = barSeries;
    }

    @Override
    protected Instant calculate(final long index) {
        return barSeries.get(index).getEnd();
    }
}
