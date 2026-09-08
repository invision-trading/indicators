package trade.invision.indicators.indicators.meta.indicator;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.constantvalue.ConstantValue;
import trade.invision.num.Num;

/**
 * {@link GetMinimumStableIndex} is a {@link Num} {@link Indicator} to provide the {@link #getMinimumStableIndex()} of
 * an {@link Indicator}.
 */
@NullMarked
public class GetMinimumStableIndex extends ConstantValue<Num> {

    /**
     * Gets a {@link GetMinimumStableIndex}.
     *
     * @param indicator the {@link Indicator}
     */
    public static GetMinimumStableIndex getMinimumStableIndex(final Indicator<?> indicator) {
        return new GetMinimumStableIndex(indicator);
    }

    protected GetMinimumStableIndex(final Indicator<?> indicator) {
        super(indicator.getSeries(), indicator.getSeries().getNumFactory().of(indicator.getMinimumStableIndex()));
    }
}
