package trade.invision.indicators.indicators.bar;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.CachelessIndicator;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

/**
 * {@link High} is a {@link Num} {@link Indicator} to provide {@link Bar#getHigh()}.
 *
 * @see <a href="https://www.investopedia.com/terms/c/candlestick.asp">Investopedia</a>
 */
@NullMarked
public class High extends CachelessIndicator<Num> {

    /**
     * @see #high(BarSeries)
     */
    public static High h(final BarSeries barSeries) {
        return high(barSeries);
    }

    /**
     * Gets a {@link High}.
     *
     * @param barSeries the {@link BarSeries}
     */
    public static High high(final BarSeries barSeries) {
        return new High(barSeries);
    }

    private final BarSeries barSeries;

    protected High(final BarSeries barSeries) {
        super(barSeries, 0);
        this.barSeries = barSeries;
    }

    @Override
    protected Num calculate(final long index) {
        return barSeries.get(index).getHigh();
    }
}
