package trade.invision.indicators.indicators.bullishbearish.local;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import java.util.function.Predicate;

import static com.google.common.base.Preconditions.checkArgument;
import static java.lang.Math.max;

/**
 * {@link AbstractLocalBullishBearishPercentage} is an abstract {@link Num} {@link Indicator} for local bullish/bearish
 * percentage {@link Indicator}s.
 */
@NullMarked
abstract class AbstractLocalBullishBearishPercentage extends Indicator<Num> {

    private final BarSeries barSeries;
    private final int length;
    private final Predicate<Bar> predicate;

    /**
     * Instantiates a new {@link AbstractLocalBullishBearishPercentage}.
     *
     * @param barSeries the {@link BarSeries}
     * @param length    the number of values to look back at
     * @param bullish   <code>true</code> for {@link Bar#isBullish()}, <code>false</code> for {@link Bar#isBearish()}
     */
    protected AbstractLocalBullishBearishPercentage(final BarSeries barSeries, final int length,
            final boolean bullish) {
        super(barSeries, 0);
        checkArgument(length > 0, "`length` must be greater than zero");
        this.barSeries = barSeries;
        this.length = length;
        predicate = bullish ? Bar::isBullish : Bar::isBearish;
    }

    @Override
    protected Num calculate(final long index) {
        // TODO this can be optimized similar to `CumulativeSum`
        final var startIndex = max(0, index - length + 1);
        final var observations = index - startIndex + 1;
        var count = 0;
        for (var seriesIndex = startIndex; seriesIndex <= index; seriesIndex++) {
            if (predicate.test(barSeries.get(seriesIndex))) {
                count++;
            }
        }
        return numOf(count).divide(observations);
    }
}
