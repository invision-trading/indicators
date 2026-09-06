package trade.invision.indicators.indicators.bar;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

/**
 * {@link Open} is a {@link Num} {@link Indicator} to provide {@link Bar#getOpen()}.
 *
 * @see <a href="https://www.investopedia.com/terms/c/candlestick.asp">Investopedia</a>
 */
@NullMarked
public class Open extends CachelessIndicator<Num> {

    /**
     * @see #open(BarSeries)
     */
    public static Open o(final BarSeries barSeries) {
        return open(barSeries);
    }

    /**
     * Gets a {@link Open}.
     *
     * @param barSeries the {@link BarSeries}
     */
    public static Open open(final BarSeries barSeries) {
        return new Open(barSeries);
    }

    private final BarSeries barSeries;

    protected Open(final BarSeries barSeries) {
        super(barSeries, 0);
        this.barSeries = barSeries;
    }

    @Override
    protected Num calculate(final long index) {
        return barSeries.get(index).getOpen();
    }
}
