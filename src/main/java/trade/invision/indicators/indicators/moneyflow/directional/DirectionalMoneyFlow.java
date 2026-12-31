package trade.invision.indicators.indicators.moneyflow.directional;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.bar.Volume;
import trade.invision.indicators.indicators.barprice.Hlc3;
import trade.invision.indicators.series.bar.Bar;
import trade.invision.indicators.series.bar.BarSeries;
import trade.invision.num.Num;

import static trade.invision.indicators.indicators.bar.Volume.volume;
import static trade.invision.indicators.indicators.barprice.Hlc3.hlc3;
import static trade.invision.indicators.indicators.operation.unary.UnaryOperation.unaryOperation;

/**
 * {@link DirectionalMoneyFlow} is a {@link Num} {@link Indicator} to provide the Directional Money Flow (DMF) of a
 * {@link Bar}.
 *
 * @see <a href="https://www.investopedia.com/terms/m/moneyflow.asp">Investopedia</a>
 */
@NullMarked
public class DirectionalMoneyFlow extends Indicator<DirectionalMoneyFlowResult> {

    /**
     * Gets {@link DirectionalMoneyFlowResult#getPositive()} from {@link #directionalMoneyFlow(BarSeries)}.
     */
    public static Indicator<Num> positiveDirectionalMoneyFlow(final BarSeries barSeries) {
        return unaryOperation(DirectionalMoneyFlowResult::getPositive, directionalMoneyFlow(barSeries));
    }

    /**
     * Gets {@link DirectionalMoneyFlowResult#getNegative()} from {@link #directionalMoneyFlow(BarSeries)}.
     */
    public static Indicator<Num> negativeDirectionalMoneyFlow(final BarSeries barSeries) {
        return unaryOperation(DirectionalMoneyFlowResult::getNegative, directionalMoneyFlow(barSeries));
    }

    /**
     * Gets a {@link DirectionalMoneyFlow}.
     *
     * @param barSeries the {@link BarSeries}
     */
    public static DirectionalMoneyFlow directionalMoneyFlow(final BarSeries barSeries) {
        return CACHE.get(new CacheKey(barSeries), key -> new DirectionalMoneyFlow(key.barSeries));
    }

    private static final Cache<CacheKey, DirectionalMoneyFlow> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        BarSeries barSeries;
    }

    private final Hlc3 hlc3;
    private final Volume volume;

    protected DirectionalMoneyFlow(final BarSeries barSeries) {
        super(barSeries, 1);
        hlc3 = (Hlc3) hlc3(barSeries).caching();
        volume = volume(barSeries);
    }

    @Override
    protected DirectionalMoneyFlowResult calculate(final long index) {
        final var result = DirectionalMoneyFlowResult.builder()
                .positive(numOf(0))
                .negative(numOf(0));
        if (index == 0) {
            return result.build();
        }
        final var previousHlc3Value = hlc3.getValue(index - 1);
        final var hlc3Value = hlc3.getValue(index);
        final var moneyFlow = hlc3Value.multiply(volume.getValue(index));
        if (hlc3Value.isGreaterThan(previousHlc3Value)) {
            result.positive(moneyFlow);
        } else if (hlc3Value.isLessThan(previousHlc3Value)) {
            result.negative(moneyFlow);
        }
        return result.build();
    }
}
