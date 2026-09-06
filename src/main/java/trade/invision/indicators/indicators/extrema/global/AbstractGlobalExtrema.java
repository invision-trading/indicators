package trade.invision.indicators.indicators.extrema.global;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.RecursiveIndicator;
import trade.invision.num.Num;

import java.util.function.BiPredicate;

/**
 * {@link AbstractGlobalExtrema} is an abstract {@link Num} {@link Indicator} for the global extrema
 * {@link Indicator}s.
 */
@NullMarked
abstract class AbstractGlobalExtrema extends RecursiveIndicator<Num> {

    private final Indicator<Num> indicator;
    private final BiPredicate<Num, Num> predicate;

    /**
     * Instantiates a new {@link AbstractGlobalExtrema}.
     *
     * @param indicator the {@link Indicator}
     * @param maximum   <code>true</code> for {@link Num#maximum(Num)}, <code>false</code> for {@link Num#minimum(Num)}
     */
    protected AbstractGlobalExtrema(final Indicator<Num> indicator, final boolean maximum) {
        super(indicator.getSeries(), 0);
        this.indicator = indicator;
        predicate = maximum ? Num::isGreaterThan : Num::isLessThan;
    }

    @Override
    protected Num calculate(final long index) {
        if (index == 0) {
            return indicator.getValue(index);
        }
        final var currentValue = indicator.getValue(index);
        final var previousValue = getValue(index - 1);
        return predicate.test(currentValue, previousValue) ? currentValue : previousValue;
    }
}
