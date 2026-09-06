package trade.invision.indicators.indicators.mf;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.cumulative.CumulativeSum;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import static com.google.common.base.Preconditions.checkArgument;
import static trade.invision.indicators.indicators.cumulative.CumulativeSum.cumulativeSum;
import static trade.invision.indicators.indicators.mf.directional.DirectionalMoneyFlow.negativeDirectionalMoneyFlow;
import static trade.invision.indicators.indicators.mf.directional.DirectionalMoneyFlow.positiveDirectionalMoneyFlow;

/**
 * {@link MoneyFlowIndex} is a {@link Num} {@link Indicator} to provide the Money Flow Index (MFI) over a
 * <code>length</code> of {@link Bar}s.
 *
 * @see <a href="https://www.investopedia.com/terms/m/mfi.asp">Investopedia</a>
 */
@NullMarked
public class MoneyFlowIndex extends Indicator<Num> {

    /**
     * @see #moneyFlowIndex(BarSeries, int)
     */
    public static MoneyFlowIndex mf(final BarSeries barSeries, final int length) {
        return moneyFlowIndex(barSeries, length);
    }

    /**
     * Gets a {@link MoneyFlowIndex}.
     *
     * @param barSeries the {@link BarSeries}
     * @param length    the number of values to look back at
     */
    public static MoneyFlowIndex moneyFlowIndex(final BarSeries barSeries, final int length) {
        return CACHE.get(new CacheKey(barSeries, length), key -> new MoneyFlowIndex(key.barSeries, key.length));
    }

    private static final Cache<CacheKey, MoneyFlowIndex> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
        int length;
    }

    private final CumulativeSum positiveMoneyFlow;
    private final CumulativeSum negativeMoneyFlow;

    protected MoneyFlowIndex(final BarSeries barSeries, final int length) {
        super(barSeries, length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        positiveMoneyFlow = cumulativeSum(positiveDirectionalMoneyFlow(barSeries), length);
        negativeMoneyFlow = cumulativeSum(negativeDirectionalMoneyFlow(barSeries), length);
    }

    @Override
    protected Num calculate(final long index) {
        final var positiveMoneyFlowSum = positiveMoneyFlow.getValue(index);
        final var negativeMoneyFlowSum = negativeMoneyFlow.getValue(index);
        return numOfHundred().subtract(numOfHundred().divide(numOfOne()
                .add(positiveMoneyFlowSum.divide(negativeMoneyFlowSum)))).ifNaN(numOfHundred());
    }
}
