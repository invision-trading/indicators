package trade.invision.indicators.indicators.operation.ternary.operations;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.operation.ternary.TernaryOperation;
import trade.invision.num.Num;

import static trade.invision.indicators.indicators.operation.ternary.TernaryOperation.ternaryOperation;

/**
 * {@link NumTernaryOperations} provides convenience static methods for creating {@link Num} {@link TernaryOperation}
 * {@link Indicator}s.
 */
@NullMarked
public final class NumTernaryOperations {

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#clamp(Num, Num)} ternary operation on the
     * given operands.
     *
     * @param num     the operand
     * @param minimum the minimum operand
     * @param maximum the maximum operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see TernaryOperation
     */
    public static Indicator<Num> clamp(final Indicator<Num> num, final Indicator<Num> minimum,
            final Indicator<Num> maximum) {
        return ternaryOperation(Num::clamp, num, minimum, maximum);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs a ternary comparison to check if <code>num</code> is
     * inclusively-exclusively between the <code>minimum</code> and <code>maximum</code> inputs.
     *
     * @param num     the input
     * @param minimum the minimum input (inclusive)
     * @param maximum the maximum input (exclusive)
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see TernaryOperation
     */
    public static Indicator<Boolean> isBetween(final Indicator<Num> num, final Indicator<Num> minimum,
            final Indicator<Num> maximum) {
        return ternaryOperation((i, min, max) -> i.isGreaterThanOrEqual(min, num.getSeries().getEpsilon()) &&
                i.isLessThan(max), num, minimum, maximum);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs a ternary comparison to check if <code>num</code> is
     * inclusively between the <code>minimum</code> and <code>maximum</code> inputs.
     *
     * @param num     the input
     * @param minimum the minimum input (inclusive)
     * @param maximum the maximum input (inclusive)
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see TernaryOperation
     */
    public static Indicator<Boolean> isBetweenInclusive(final Indicator<Num> num, final Indicator<Num> minimum,
            final Indicator<Num> maximum) {
        return ternaryOperation((i, min, max) -> i.isGreaterThanOrEqual(min, num.getSeries().getEpsilon()) &&
                i.isLessThanOrEqual(max, num.getSeries().getEpsilon()), num, minimum, maximum);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs a ternary comparison to check if <code>num</code> is
     * exclusively between the <code>minimum</code> and <code>maximum</code> inputs.
     *
     * @param num     the input
     * @param minimum the minimum input (exclusive)
     * @param maximum the maximum input (exclusive)
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see TernaryOperation
     */
    public static Indicator<Boolean> isBetweenExclusive(final Indicator<Num> num, final Indicator<Num> minimum,
            final Indicator<Num> maximum) {
        return ternaryOperation((i, min, max) -> i.isGreaterThan(min) && i.isLessThan(max), num, minimum, maximum);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that performs an <code>if-else</code> ternary operation on the given
     * operands.
     *
     * @param conditional    the conditional
     * @param trueCondition  the true condition
     * @param falseCondition the false condition
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see TernaryOperation
     */
    public static Indicator<Num> ifElse(final Indicator<Boolean> conditional,
            final Indicator<Num> trueCondition, final Indicator<Num> falseCondition) {
        return ternaryOperation((c, t, f) -> c ? t : f, conditional, trueCondition, falseCondition);
    }
}
