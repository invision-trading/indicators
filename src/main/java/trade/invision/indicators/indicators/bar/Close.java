package trade.invision.indicators.indicators.bar;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

/**
 * {@link Close} is a {@link Num} {@link Indicator} to provide {@link Bar#getClose()}.
 *
 * @see <a href="https://www.investopedia.com/terms/c/candlestick.asp">Investopedia</a>
 */
@NullMarked
public class Close extends CachelessIndicator<Num> {

    /**
     * @see #close(BarSeries)
     */
    public static Close c(final BarSeries barSeries) {
        return close(barSeries);
    }

    /**
     * Gets a {@link Close}.
     *
     * @param barSeries the {@link BarSeries}
     */
    public static Close close(final BarSeries barSeries) {
        return new Close(barSeries);
    }

    private final BarSeries barSeries;

    protected Close(final BarSeries barSeries) {
        super(barSeries, 0);
        this.barSeries = barSeries;
    }

    @Override
    protected Num calculate(final long index) {
        return barSeries.get(index).getClose();
    }
}
