package trade.invision.indicators.indicators.operation.binary.operations;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.operation.binary.BinaryOperation;

import static trade.invision.indicators.indicators.operation.binary.BinaryOperation.binaryOperation;

/**
 * {@link BooleanBinaryOperations} provides convenience static methods for creating {@link Boolean}
 * {@link BinaryOperation} {@link Indicator}s.
 */
@NullMarked
public final class BooleanBinaryOperations {

    /**
     * Creates a {@link Boolean} {@link Indicator} that invokes the logical <i>AND</i> binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> and(final Indicator<Boolean> left, final Indicator<Boolean> right) {
        return binaryOperation((l, r) -> l & r, left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that invokes the logical <i>OR</i> binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> or(final Indicator<Boolean> left, final Indicator<Boolean> right) {
        return binaryOperation((l, r) -> l | r, left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that invokes the logical <i>XOR</i> (exclusive OR) binary operation
     * on the given operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> xor(final Indicator<Boolean> left, final Indicator<Boolean> right) {
        return binaryOperation((l, r) -> l ^ r, left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs a boolean equality binary comparison using the given
     * inputs.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> isEqual(final Indicator<Boolean> left, final Indicator<Boolean> right) {
        return binaryOperation((l, r) -> l == r, left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs a boolean inequality binary comparison using the given
     * inputs.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> isNotEqual(final Indicator<Boolean> left, final Indicator<Boolean> right) {
        return binaryOperation((l, r) -> l != r, left, right);
    }
}
