package trade.invision.indicators.indicators.meta.series;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.constantvalue.ConstantValue;
import trade.invision.indicators.series.Series;
import trade.invision.num.Num;

/**
 * {@link GetEpsilon} is a {@link Num} {@link Indicator} to provide the {@link Series#getEpsilon()} of the given
 * {@link Series}.
 */
@NullMarked
public class GetEpsilon extends ConstantValue<Num> {

    /**
     * Gets a {@link GetEpsilon}.
     *
     * @param series the {@link #getSeries()}
     */
    public static GetEpsilon getEpsilon(final Series<?> series) {
        return new GetEpsilon(series);
    }

    protected GetEpsilon(final Series<?> series) {
        final var epsilon = series.getEpsilon();
        super(series, epsilon != null ? epsilon : series.getNumFactory().of(0));
    }
}
