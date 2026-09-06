package trade.invision.indicators.indicators.bb;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.ma.MovingAverageSupplier;
import trade.invision.indicators.indicators.statistical.StandardDeviation;
import trade.invision.num.Num;

import java.util.HashSet;
import java.util.Set;

import static com.google.common.base.Preconditions.checkArgument;
import static trade.invision.indicators.indicators.bb.BollingerBandsResultType.BANDWIDTH;
import static trade.invision.indicators.indicators.bb.BollingerBandsResultType.LOWER_BAND;
import static trade.invision.indicators.indicators.bb.BollingerBandsResultType.MIDDLE_BAND;
import static trade.invision.indicators.indicators.bb.BollingerBandsResultType.PERCENT_B;
import static trade.invision.indicators.indicators.bb.BollingerBandsResultType.UPPER_BAND;
import static trade.invision.indicators.indicators.operation.unary.UnaryOperation.unaryOperation;
import static trade.invision.indicators.indicators.statistical.StandardDeviation.standardDeviation;

/**
 * {@link BollingerBands} is a {@link Num} {@link Indicator} to provide the Bollinger Bands (BB) over a
 * <code>length</code> of values.
 *
 * @see <a href="https://www.investopedia.com/terms/b/bollingerbands.asp">Investopedia</a>
 */
@NullMarked
public class BollingerBands extends Indicator<BollingerBandsResult> {

    /**
     * @see #bollingerBandsMiddleBand(Indicator, int, Num, MovingAverageSupplier, boolean)
     */
    public static Indicator<Num> bbMiddleBand(final Indicator<Num> indicator, final int length, final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return bollingerBandsMiddleBand(indicator, length, multiplier, movingAverageSupplier, unbiased);
    }

    /**
     * Gets {@link BollingerBandsResult#getMiddleBand} from
     * {@link #bollingerBands(Indicator, Set, int, Num, MovingAverageSupplier, boolean)}.
     */
    public static Indicator<Num> bollingerBandsMiddleBand(final Indicator<Num> indicator, final int length,
            final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return unaryOperation(BollingerBandsResult::getMiddleBand,
                bollingerBands(indicator, Set.of(MIDDLE_BAND), length, multiplier, movingAverageSupplier, unbiased));
    }

    /**
     * @see #bollingerBandsUpperBand(Indicator, int, Num, MovingAverageSupplier, boolean)
     */
    public static Indicator<Num> bbUpperBand(final Indicator<Num> indicator, final int length, final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return bollingerBandsUpperBand(indicator, length, multiplier, movingAverageSupplier, unbiased);
    }

    /**
     * Gets {@link BollingerBandsResult#getUpperBand} from
     * {@link #bollingerBands(Indicator, Set, int, Num, MovingAverageSupplier, boolean)}.
     */
    public static Indicator<Num> bollingerBandsUpperBand(final Indicator<Num> indicator, final int length,
            final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return unaryOperation(BollingerBandsResult::getUpperBand,
                bollingerBands(indicator, Set.of(UPPER_BAND), length, multiplier, movingAverageSupplier, unbiased));
    }

    /**
     * @see #bollingerBandsLowerBand(Indicator, int, Num, MovingAverageSupplier, boolean)
     */
    public static Indicator<Num> bbLowerBand(final Indicator<Num> indicator, final int length, final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return bollingerBandsLowerBand(indicator, length, multiplier, movingAverageSupplier, unbiased);
    }

    /**
     * Gets {@link BollingerBandsResult#getLowerBand} from
     * {@link #bollingerBands(Indicator, Set, int, Num, MovingAverageSupplier, boolean)}.
     */
    public static Indicator<Num> bollingerBandsLowerBand(final Indicator<Num> indicator, final int length,
            final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return unaryOperation(BollingerBandsResult::getLowerBand,
                bollingerBands(indicator, Set.of(LOWER_BAND), length, multiplier, movingAverageSupplier, unbiased));
    }

    /**
     * @see #bollingerBandsBandwidth(Indicator, int, Num, MovingAverageSupplier, boolean)
     */
    public static Indicator<Num> bbBandwidth(final Indicator<Num> indicator, final int length, final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return bollingerBandsBandwidth(indicator, length, multiplier, movingAverageSupplier, unbiased);
    }

    /**
     * Gets {@link BollingerBandsResult#getBandwidth} from
     * {@link #bollingerBands(Indicator, Set, int, Num, MovingAverageSupplier, boolean)}.
     */
    public static Indicator<Num> bollingerBandsBandwidth(final Indicator<Num> indicator, final int length,
            final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return unaryOperation(BollingerBandsResult::getBandwidth,
                bollingerBands(indicator, Set.of(BANDWIDTH), length, multiplier, movingAverageSupplier, unbiased));
    }

    /**
     * @see #bollingerBandsPercentB(Indicator, int, Num, MovingAverageSupplier, boolean)
     */
    public static Indicator<Num> bbPercentB(final Indicator<Num> indicator, final int length, final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return bollingerBandsPercentB(indicator, length, multiplier, movingAverageSupplier, unbiased);
    }

    /**
     * Gets {@link BollingerBandsResult#getPercentB} from
     * {@link #bollingerBands(Indicator, Set, int, Num, MovingAverageSupplier, boolean)}.
     */
    public static Indicator<Num> bollingerBandsPercentB(final Indicator<Num> indicator, final int length,
            final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return unaryOperation(BollingerBandsResult::getPercentB,
                bollingerBands(indicator, Set.of(PERCENT_B), length, multiplier, movingAverageSupplier, unbiased));
    }

    /**
     * @see #bollingerBands(Indicator, Set, int, Num, MovingAverageSupplier, boolean)
     */
    public static BollingerBands bb(final Indicator<Num> indicator,
            final Set<BollingerBandsResultType> resultTypes, final int length, final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        return bollingerBands(indicator, resultTypes, length, multiplier, movingAverageSupplier, unbiased);
    }

    /**
     * Gets a {@link BollingerBands}.
     *
     * @param indicator             the {@link Indicator}
     * @param resultTypes           the {@link BollingerBandsResultType} {@link Set}
     * @param length                the number of values to look back at
     * @param multiplier            the multiplier (typically 2)
     * @param movingAverageSupplier the {@link MovingAverageSupplier}
     * @param unbiased              <code>true</code> to use <code>n - 1</code> (unbiased) for the divisor in the
     *                              standard deviation calculation, <code>false</code> to use <code>n</code> (biased)
     */
    public static synchronized BollingerBands bollingerBands(final Indicator<Num> indicator,
            final Set<BollingerBandsResultType> resultTypes, final int length, final Num multiplier,
            final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        final var cacheKey = new CacheKey(indicator, length, multiplier, movingAverageSupplier, unbiased);
        var bollingerBands = CACHE.getIfPresent(cacheKey);
        if (bollingerBands == null) {
            bollingerBands = new BollingerBands(indicator, resultTypes, length, multiplier,
                    movingAverageSupplier, unbiased);
            CACHE.put(cacheKey, bollingerBands);
        } else {
            bollingerBands.resultTypes.addAll(resultTypes);
            bollingerBands.purgeCache();
        }
        return bollingerBands;
    }

    private static final Cache<CacheKey, BollingerBands> CACHE = Caffeine.newBuilder().weakValues().build();

    @Value
    private static class CacheKey {

        Indicator<Num> indicator;
        int length;
        Num multiplier;
        MovingAverageSupplier movingAverageSupplier;
        boolean unbiased;
    }

    private final Indicator<Num> indicator;
    private final Set<BollingerBandsResultType> resultTypes;
    private final Num multiplier;
    private final StandardDeviation standardDeviation;
    private final Indicator<Num> averagingIndicator;

    protected BollingerBands(final Indicator<Num> indicator, final Set<BollingerBandsResultType> resultTypes,
            final int length,
            final Num multiplier, final MovingAverageSupplier movingAverageSupplier, final boolean unbiased) {
        super(indicator.getSeries(), length - 1);
        checkArgument(length > 0, "`length` must be greater than zero!");
        checkArgument(resultTypes != null && !resultTypes.isEmpty(), "`resultTypes` must not be null or empty!");
        this.indicator = indicator;
        this.resultTypes = new HashSet<>(resultTypes);
        this.multiplier = multiplier;
        standardDeviation = standardDeviation(indicator, length, unbiased);
        averagingIndicator = movingAverageSupplier.supply(indicator, length);
    }

    @Override
    protected BollingerBandsResult calculate(final long index) {
        final var result = BollingerBandsResult.builder();
        final var middleBand = averagingIndicator.getValue(index);
        result.middleBand(middleBand);
        if (resultTypes.contains(UPPER_BAND) || resultTypes.contains(LOWER_BAND) ||
                resultTypes.contains(BANDWIDTH) || resultTypes.contains(PERCENT_B)) {
            final var stdDev = standardDeviation.getValue(index);
            final var stdDevMultiplied = stdDev.multiply(multiplier);
            final var upperBand = middleBand.add(stdDevMultiplied);
            result.upperBand(upperBand);
            final var lowerBand = middleBand.subtract(stdDevMultiplied);
            result.lowerBand(lowerBand);
            if (resultTypes.contains(BANDWIDTH)) {
                result.bandwidth(upperBand.subtract(lowerBand).divide(middleBand));
            }
            if (resultTypes.contains(PERCENT_B)) {
                result.percentB(indicator.getValue(index).subtract(lowerBand).divide(upperBand.subtract(lowerBand)));
            }
        }
        return result.build();
    }
}
