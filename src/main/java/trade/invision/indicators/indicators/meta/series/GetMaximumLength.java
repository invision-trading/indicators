package trade.invision.indicators.indicators.meta.series;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.constantvalue.ConstantValue;
import trade.invision.indicators.series.Series;
import trade.invision.num.Num;

/**
 * {@link GetMaximumLength} is a {@link Num} {@link Indicator} to provide the {@link Series#getMaximumLength()} of the
 * given {@link Series}.
 */
@NullMarked
public class GetMaximumLength extends ConstantValue<Num> {

    /**
     * Gets a {@link GetMaximumLength}.
     *
     * @param series the {@link #getSeries()}
     */
    public static GetMaximumLength getMaximumLength(final Series<?> series) {
        return new GetMaximumLength(series);
    }

    protected GetMaximumLength(final Series<?> series) {
        super(series, series.getNumFactory().of(series.getMaximumLength()));
    }
}
