package trade.invision.indicators.indicators.movingaverage;

import com.google.errorprone.annotations.Immutable;
import lombok.Builder;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.movingaverage.exponential.DoubleExponentialMovingAverage;
import trade.invision.indicators.indicators.movingaverage.exponential.ExponentialMovingAverage;
import trade.invision.indicators.indicators.movingaverage.exponential.TripleExponentialMovingAverage;
import trade.invision.indicators.indicators.movingaverage.kaufmansadaptive.KaufmansAdaptiveMovingAverage;
import trade.invision.num.Num;

import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.DOUBLE_EXPONENTIAL;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.EXPONENTIAL;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.HULL;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.KAUFMANS_ADAPTIVE;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.LEAST_SQUARES;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.LINEARLY_WEIGHTED;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.PREDICTIVE_LEAST_SQUARES;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.SIMPLE;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.TRIPLE_EXPONENTIAL;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.WEIGHTED;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.WELLES_WILDER;
import static trade.invision.indicators.indicators.movingaverage.MovingAverageType.ZERO_LAG_EXPONENTIAL;
import static trade.invision.indicators.indicators.movingaverage.exponential.DoubleExponentialMovingAverage.doubleExponentialMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.exponential.ExponentialMovingAverage.exponentialMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.exponential.TripleExponentialMovingAverage.tripleExponentialMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.exponential.WellesWilderMovingAverage.wellesWilderMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.exponential.ZeroLagExponentialMovingAverage.zeroLagExponentialMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.hull.HullMovingAverage.hullMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.kaufmansadaptive.KaufmansAdaptiveMovingAverage.kaufmansAdaptiveMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.leastsquares.LeastSquaresMovingAverage.leastSquaresMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.leastsquares.PredictiveLeastSquaresMovingAverage.predictiveLeastSquaresMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.simple.SimpleMovingAverage.simpleMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.weighted.LinearlyWeightedMovingAverage.linearlyWeightedMovingAverage;
import static trade.invision.indicators.indicators.movingaverage.weighted.WeightedMovingAverage.weightedMovingAverage;

/**
 * {@link MovingAverageSupplier} supplies a moving average {@link Indicator} configured with the given options.
 */
@Value @Builder(toBuilder = true)
@Immutable
@NullMarked
public class MovingAverageSupplier {

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #simpleBuilder()}.
     */
    public static MovingAverageSupplier simple() {
        return simpleBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to {@link MovingAverageType#SIMPLE}.
     */
    public static MovingAverageSupplier.Builder simpleBuilder() {
        return MovingAverageSupplier.builder().type(SIMPLE);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #exponentialBuilder()}.
     */
    public static MovingAverageSupplier exponential() {
        return exponentialBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#EXPONENTIAL}.
     */
    public static MovingAverageSupplier.Builder exponentialBuilder() {
        return MovingAverageSupplier.builder().type(EXPONENTIAL);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #doubleExponentialBuilder()}.
     */
    public static MovingAverageSupplier doubleExponential() {
        return doubleExponentialBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#DOUBLE_EXPONENTIAL}.
     */
    public static MovingAverageSupplier.Builder doubleExponentialBuilder() {
        return MovingAverageSupplier.builder().type(DOUBLE_EXPONENTIAL);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #tripleExponentialBuilder()}.
     */
    public static MovingAverageSupplier tripleExponential() {
        return tripleExponentialBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#TRIPLE_EXPONENTIAL}.
     */
    public static MovingAverageSupplier.Builder tripleExponentialBuilder() {
        return MovingAverageSupplier.builder().type(TRIPLE_EXPONENTIAL);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #wellesWilderBuilder()}.
     */
    public static MovingAverageSupplier wellesWilder() {
        return wellesWilderBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#WELLES_WILDER}.
     */
    public static MovingAverageSupplier.Builder wellesWilderBuilder() {
        return MovingAverageSupplier.builder().type(WELLES_WILDER);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #zeroLagExponentialBuilder()}.
     */
    public static MovingAverageSupplier zeroLagExponential() {
        return zeroLagExponentialBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#ZERO_LAG_EXPONENTIAL}.
     */
    public static MovingAverageSupplier.Builder zeroLagExponentialBuilder() {
        return MovingAverageSupplier.builder().type(ZERO_LAG_EXPONENTIAL);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #hullBuilder()}.
     */
    public static MovingAverageSupplier hull() {
        return hullBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to {@link MovingAverageType#HULL}.
     */
    public static MovingAverageSupplier.Builder hullBuilder() {
        return MovingAverageSupplier.builder().type(HULL);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #kaufmansAdaptiveBuilder()}.
     */
    public static MovingAverageSupplier kaufmansAdaptive() {
        return kaufmansAdaptiveBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#KAUFMANS_ADAPTIVE}.
     */
    public static MovingAverageSupplier.Builder kaufmansAdaptiveBuilder() {
        return MovingAverageSupplier.builder().type(KAUFMANS_ADAPTIVE);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #leastSquaresBuilder()}.
     */
    public static MovingAverageSupplier leastSquares() {
        return leastSquaresBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#LEAST_SQUARES}.
     */
    public static MovingAverageSupplier.Builder leastSquaresBuilder() {
        return MovingAverageSupplier.builder().type(LEAST_SQUARES);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #predictiveLeastSquaresBuilder()}.
     */
    public static MovingAverageSupplier predictiveLeastSquares() {
        return predictiveLeastSquaresBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#PREDICTIVE_LEAST_SQUARES}.
     */
    public static MovingAverageSupplier.Builder predictiveLeastSquaresBuilder() {
        return MovingAverageSupplier.builder().type(PREDICTIVE_LEAST_SQUARES);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #weightedBuilder()}.
     */
    public static MovingAverageSupplier weighted() {
        return weightedBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#WEIGHTED}.
     */
    public static MovingAverageSupplier.Builder weightedBuilder() {
        return MovingAverageSupplier.builder().type(WEIGHTED);
    }

    /**
     * Calls {@link MovingAverageSupplier.Builder#build()} on {@link #linearlyWeightedBuilder()}.
     */
    public static MovingAverageSupplier linearlyWeighted() {
        return linearlyWeightedBuilder().build();
    }

    /**
     * Creates a {@link MovingAverageSupplier.Builder} with {@link #getType()} set to
     * {@link MovingAverageType#LINEARLY_WEIGHTED}.
     */
    public static MovingAverageSupplier.Builder linearlyWeightedBuilder() {
        return MovingAverageSupplier.builder().type(LINEARLY_WEIGHTED);
    }

    /**
     * The {@link MovingAverageType}.
     */
    MovingAverageType type;
    /**
     * The <code>smoothing</code> argument for {@link ExponentialMovingAverage}, {@link DoubleExponentialMovingAverage},
     * and {@link TripleExponentialMovingAverage}.
     */
    @Nullable Num smoothing;
    /**
     * The <code>fastLength</code> argument for {@link KaufmansAdaptiveMovingAverage}.
     */
    @Nullable Integer fastLength;
    /**
     * The <code>slowLength</code> argument for {@link KaufmansAdaptiveMovingAverage}.
     */
    @Nullable Integer slowLength;

    /**
     * Creates a moving average {@link Num} {@link Indicator} of the given {@link #getType()} and configured with the
     * given options.
     *
     * @param indicator the {@link Num} {@link Indicator} to apply the moving average to
     * @param length    the moving average length
     *
     * @return the moving average {@link Num} {@link Indicator}
     */
    public Indicator<Num> supply(final Indicator<Num> indicator, final int length) {
        return switch (type) {
            case SIMPLE -> simpleMovingAverage(indicator, length);
            case EXPONENTIAL -> smoothing != null ?
                    exponentialMovingAverage(indicator, length, smoothing) :
                    exponentialMovingAverage(indicator, length);
            case DOUBLE_EXPONENTIAL -> smoothing != null ?
                    doubleExponentialMovingAverage(indicator, length, smoothing) :
                    doubleExponentialMovingAverage(indicator, length);
            case TRIPLE_EXPONENTIAL -> smoothing != null ?
                    tripleExponentialMovingAverage(indicator, length, smoothing) :
                    tripleExponentialMovingAverage(indicator, length);
            case WELLES_WILDER -> wellesWilderMovingAverage(indicator, length);
            case ZERO_LAG_EXPONENTIAL -> zeroLagExponentialMovingAverage(indicator, length);
            case HULL -> hullMovingAverage(indicator, length);
            case KAUFMANS_ADAPTIVE -> slowLength != null && fastLength != null ?
                    kaufmansAdaptiveMovingAverage(indicator, length, fastLength, slowLength) :
                    kaufmansAdaptiveMovingAverage(indicator, length);
            case LEAST_SQUARES -> leastSquaresMovingAverage(indicator, length);
            case PREDICTIVE_LEAST_SQUARES -> predictiveLeastSquaresMovingAverage(indicator, length);
            case WEIGHTED -> weightedMovingAverage(indicator, length);
            case LINEARLY_WEIGHTED -> linearlyWeightedMovingAverage(indicator, length);
        };
    }
}
