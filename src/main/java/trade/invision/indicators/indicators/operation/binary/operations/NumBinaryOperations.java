package trade.invision.indicators.indicators.operation.binary.operations;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.operation.binary.BinaryOperation;
import trade.invision.num.Num;

import static trade.invision.indicators.indicators.operation.binary.BinaryOperation.binaryOperation;

/**
 * {@link NumBinaryOperations} provides convenience static methods for creating {@link Num} {@link BinaryOperation}
 * {@link Indicator}s.
 */
@NullMarked
public final class NumBinaryOperations {

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#add(Num)} binary operation on the given
     * operands.
     *
     * @param augend the augend operand
     * @param addend the addend operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> add(final Indicator<Num> augend, final Indicator<Num> addend) {
        return binaryOperation(Num::add, augend, addend);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#subtract(Num)} binary operation on the given
     * operands.
     *
     * @param minuend    the minuend operand
     * @param subtrahend the subtrahend operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> subtract(final Indicator<Num> minuend, final Indicator<Num> subtrahend) {
        return binaryOperation(Num::subtract, minuend, subtrahend);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#multiply(Num)} binary operation on the given
     * operands.
     *
     * @param multiplicand the multiplicand operand
     * @param multiplier   the multiplier operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> multiply(final Indicator<Num> multiplicand, final Indicator<Num> multiplier) {
        return binaryOperation(Num::multiply, multiplicand, multiplier);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#divide(Num)} binary operation on the given
     * operands.
     *
     * @param dividend the dividend operand
     * @param divisor  the divisor operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> divide(final Indicator<Num> dividend, final Indicator<Num> divisor) {
        return binaryOperation(Num::divide, dividend, divisor);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#mod(Num)} binary operation on the given
     * operands.
     *
     * @param dividend the dividend operand
     * @param divisor  the divisor operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> mod(final Indicator<Num> dividend, final Indicator<Num> divisor) {
        return binaryOperation(Num::mod, dividend, divisor);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#remainder(Num)} binary operation on the given
     * operands.
     *
     * @param dividend the dividend operand
     * @param divisor  the divisor operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> remainder(final Indicator<Num> dividend, final Indicator<Num> divisor) {
        return binaryOperation(Num::remainder, dividend, divisor);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#pow(Num)} binary operation on the given
     * operands.
     *
     * @param base     the base operand
     * @param exponent the exponent operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> pow(final Indicator<Num> base, final Indicator<Num> exponent) {
        return binaryOperation(Num::pow, base, exponent);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#power(Num)} binary operation on the given
     * operands.
     *
     * @param base     the base operand
     * @param exponent the exponent operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> power(final Indicator<Num> base, final Indicator<Num> exponent) {
        return binaryOperation(Num::power, base, exponent);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#nthRoot(Num)} binary operation on the given
     * operands.
     *
     * @param radicand the radicand operand
     * @param degree   the degree operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> nthRoot(final Indicator<Num> radicand, final Indicator<Num> degree) {
        return binaryOperation(Num::nthRoot, radicand, degree);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#log(Num)} binary operation on the given
     * operands.
     *
     * @param antiLogarithm the anti-logarithm operand
     * @param base          the base operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> log(final Indicator<Num> antiLogarithm, final Indicator<Num> base) {
        return binaryOperation(Num::log, antiLogarithm, base);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#logarithm(Num)} binary operation on the given
     * operands.
     *
     * @param antiLogarithm the anti-logarithm operand
     * @param base          the base operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> logarithm(final Indicator<Num> antiLogarithm, final Indicator<Num> base) {
        return binaryOperation(Num::logarithm, antiLogarithm, base);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#atan2(Num)} binary operation on the given
     * operands.
     *
     * @param y the y operand
     * @param x the x operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> atan2(final Indicator<Num> y, final Indicator<Num> x) {
        return binaryOperation(Num::atan2, y, x);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#inverseTangent2(Num)} binary operation on the
     * given operands.
     *
     * @param y the y operand
     * @param x the x operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> inverseTangent2(final Indicator<Num> y, final Indicator<Num> x) {
        return binaryOperation(Num::inverseTangent2, y, x);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#hypot(Num)} binary operation on the given
     * operands.
     *
     * @param x the x operand
     * @param y the y operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> hypot(final Indicator<Num> x, final Indicator<Num> y) {
        return binaryOperation(Num::hypot, x, y);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#hypotenuse(Num)} binary operation on the
     * given operands.
     *
     * @param x the x operand
     * @param y the y operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> hypotenuse(final Indicator<Num> x, final Indicator<Num> y) {
        return binaryOperation(Num::hypotenuse, x, y);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#avg(Num)} binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> avg(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::avg, left, right);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#average(Num)} binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> average(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::average, left, right);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#min(Num)} binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> min(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::min, left, right);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#minimum(Num)} binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> minimum(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::minimum, left, right);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#max(Num)} binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> max(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::max, left, right);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#maximum(Num)} binary operation on the given
     * operands.
     *
     * @param left  the left operand
     * @param right the right operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> maximum(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::maximum, left, right);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#ifNaN(Num)} binary operation on the given
     * operands.
     *
     * @param num         the operand
     * @param replacement the replacement operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Num> ifNaN(final Indicator<Num> num, final Indicator<Num> replacement) {
        return binaryOperation(Num::ifNaN, num, replacement);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isEqual(Num, Num)} binary comparison
     * using the given inputs.
     *
     * @param left  the left input
     * @param right the right input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> isEqual(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation((l, r) -> l.isEqual(r, left.getSeries().getEpsilon()), left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isLessThan(Num)} binary comparison using
     * the given inputs.
     *
     * @param left  the left input
     * @param right the right input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> isLessThan(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::isLessThan, left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isLessThanOrEqual(Num, Num)} binary
     * comparison using the given inputs.
     *
     * @param left  the left input
     * @param right the right input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> isLessThanOrEqual(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation((l, r) -> l.isLessThanOrEqual(r, left.getSeries().getEpsilon()), left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isGreaterThan(Num)} binary comparison
     * using the given inputs.
     *
     * @param left  the left input
     * @param right the right input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> isGreaterThan(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation(Num::isGreaterThan, left, right);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isGreaterThanOrEqual(Num, Num)} binary
     * comparison using the given inputs.
     *
     * @param left  the left input
     * @param right the right input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see BinaryOperation
     */
    public static Indicator<Boolean> isGreaterThanOrEqual(final Indicator<Num> left, final Indicator<Num> right) {
        return binaryOperation((l, r) -> l.isGreaterThanOrEqual(r, left.getSeries().getEpsilon()), left, right);
    }
}
