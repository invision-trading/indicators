package trade.invision.indicators.indicators.operation.unary.operations;

import org.jspecify.annotations.NullMarked;
import trade.invision.indicators.indicators.Indicator;
import trade.invision.indicators.indicators.operation.unary.UnaryOperation;
import trade.invision.num.Num;

import java.math.MathContext;
import java.math.RoundingMode;

import static trade.invision.indicators.indicators.operation.unary.UnaryOperation.unaryOperation;

/**
 * {@link NumUnaryOperations} provides convenience static methods for creating {@link Num} {@link UnaryOperation}
 * {@link Indicator}s.
 */
@NullMarked
public final class NumUnaryOperations {

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#square()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> square(final Indicator<Num> operand) {
        return unaryOperation(Num::square, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#cube()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> cube(final Indicator<Num> operand) {
        return unaryOperation(Num::cube, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#exponential()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> exponential(final Indicator<Num> operand) {
        return unaryOperation(Num::exponential, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#squareRoot()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> squareRoot(final Indicator<Num> operand) {
        return unaryOperation(Num::squareRoot, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#cubeRoot()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> cubeRoot(final Indicator<Num> operand) {
        return unaryOperation(Num::cubeRoot, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#ln()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> ln(final Indicator<Num> operand) {
        return unaryOperation(Num::ln, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#log10()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> log10(final Indicator<Num> operand) {
        return unaryOperation(Num::log10, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#log2()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> log2(final Indicator<Num> operand) {
        return unaryOperation(Num::log2, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#absoluteValue()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> absoluteValue(final Indicator<Num> operand) {
        return unaryOperation(Num::absoluteValue, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#negate()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> negate(final Indicator<Num> operand) {
        return unaryOperation(Num::negate, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#reciprocal()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> reciprocal(final Indicator<Num> operand) {
        return unaryOperation(Num::reciprocal, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#increment()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> increment(final Indicator<Num> operand) {
        return unaryOperation(Num::increment, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#decrement()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> decrement(final Indicator<Num> operand) {
        return unaryOperation(Num::decrement, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#floor()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> floor(final Indicator<Num> operand) {
        return unaryOperation(Num::floor, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#ceil()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> ceil(final Indicator<Num> operand) {
        return unaryOperation(Num::ceil, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#degrees()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> degrees(final Indicator<Num> operand) {
        return unaryOperation(Num::degrees, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#radians()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> radians(final Indicator<Num> operand) {
        return unaryOperation(Num::radians, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#sin()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> sin(final Indicator<Num> operand) {
        return unaryOperation(Num::sin, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#cos()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> cos(final Indicator<Num> operand) {
        return unaryOperation(Num::cos, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#tan()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> tan(final Indicator<Num> operand) {
        return unaryOperation(Num::tan, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#asin()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> asin(final Indicator<Num> operand) {
        return unaryOperation(Num::asin, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#acos()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> acos(final Indicator<Num> operand) {
        return unaryOperation(Num::acos, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#atan()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> atan(final Indicator<Num> operand) {
        return unaryOperation(Num::atan, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#sinh()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> sinh(final Indicator<Num> operand) {
        return unaryOperation(Num::sinh, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#cosh()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> cosh(final Indicator<Num> operand) {
        return unaryOperation(Num::cosh, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#tanh()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> tanh(final Indicator<Num> operand) {
        return unaryOperation(Num::tanh, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#asinh()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> asinh(final Indicator<Num> operand) {
        return unaryOperation(Num::asinh, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#acosh()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> acosh(final Indicator<Num> operand) {
        return unaryOperation(Num::acosh, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#atanh()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> atanh(final Indicator<Num> operand) {
        return unaryOperation(Num::atanh, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#integerPart()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> integerPart(final Indicator<Num> operand) {
        return unaryOperation(Num::integerPart, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#fractionalPart()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> fractionalPart(final Indicator<Num> operand) {
        return unaryOperation(Num::fractionalPart, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#round()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> round(final Indicator<Num> operand) {
        return unaryOperation(Num::round, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#round(int)} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     * @param scale   the scale
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> round(final Indicator<Num> operand, final int scale) {
        return unaryOperation(o -> o.round(scale), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#round(RoundingMode)} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand      the operand
     * @param roundingMode the {@link RoundingMode}
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> round(final Indicator<Num> operand, final RoundingMode roundingMode) {
        return unaryOperation(o -> o.round(roundingMode), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#round(int, RoundingMode)} unary operation on
     * the given <code>operand</code>.
     *
     * @param operand      the operand
     * @param scale        the scale
     * @param roundingMode the {@link RoundingMode}
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> round(final Indicator<Num> operand, final int scale, final RoundingMode roundingMode) {
        return unaryOperation(o -> o.round(scale, roundingMode), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#significantFigures(int)} unary operation on
     * the given <code>operand</code>.
     *
     * @param operand            the operand
     * @param significantFigures the significant figures
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> significantFigures(final Indicator<Num> operand, final int significantFigures) {
        return unaryOperation(o -> o.significantFigures(significantFigures), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#significantFigures(int, RoundingMode)} unary
     * operation on the given <code>operand</code>.
     *
     * @param operand            the operand
     * @param significantFigures the significant figures
     * @param roundingMode       the {@link RoundingMode}
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> significantFigures(final Indicator<Num> operand, final int significantFigures,
            final RoundingMode roundingMode) {
        return unaryOperation(o -> o.significantFigures(significantFigures, roundingMode), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#significantFigures(MathContext)} unary
     * operation on the given <code>operand</code>.
     *
     * @param operand     the operand
     * @param mathContext the {@link MathContext}
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> significantFigures(final Indicator<Num> operand, final MathContext mathContext) {
        return unaryOperation(o -> o.significantFigures(mathContext), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#mantissa()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> mantissa(final Indicator<Num> operand) {
        return unaryOperation(Num::mantissa, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#exponent()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> exponent(final Indicator<Num> operand) {
        return unaryOperation(o -> operand.getSeries().getNumFactory().of(o.exponent()), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#signum()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> signum(final Indicator<Num> operand) {
        return unaryOperation(o -> operand.getSeries().getNumFactory().of(o.signum()), operand);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isNegative()} unary comparison using the
     * given <code>input</code>.
     *
     * @param input the input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Boolean> isNegative(final Indicator<Num> input) {
        return unaryOperation(Num::isNegative, input);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isNegativeOrZero(Num)} unary comparison
     * using the given <code>input</code>.
     *
     * @param input the input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Boolean> isNegativeOrZero(final Indicator<Num> input) {
        return unaryOperation(o -> o.isNegativeOrZero(input.getSeries().getEpsilon()), input);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isPositive()} unary comparison using the
     * given <code>input</code>.
     *
     * @param input the input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Boolean> isPositive(final Indicator<Num> input) {
        return unaryOperation(Num::isPositive, input);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isPositiveOrZero(Num)} unary comparison
     * using the given <code>input</code>.
     *
     * @param input the input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Boolean> isPositiveOrZero(final Indicator<Num> input) {
        return unaryOperation(o -> o.isPositiveOrZero(input.getSeries().getEpsilon()), input);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isZero(Num)} unary comparison using the
     * given <code>input</code>.
     *
     * @param input the input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Boolean> isZero(final Indicator<Num> input) {
        return unaryOperation(o -> o.isZero(input.getSeries().getEpsilon()), input);
    }

    /**
     * Creates a {@link Boolean} {@link Indicator} that performs the {@link Num#isNaN()} unary comparison using the
     * given <code>input</code>.
     *
     * @param input the input
     *
     * @return the {@link Boolean} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Boolean> isNaN(final Indicator<Num> input) {
        return unaryOperation(Num::isNaN, input);
    }
}
