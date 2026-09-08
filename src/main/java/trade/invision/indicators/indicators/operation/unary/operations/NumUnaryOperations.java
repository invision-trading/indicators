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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#exp()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> exp(final Indicator<Num> operand) {
        return unaryOperation(Num::exp, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#sqrt()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> sqrt(final Indicator<Num> operand) {
        return unaryOperation(Num::sqrt, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#cbrt()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> cbrt(final Indicator<Num> operand) {
        return unaryOperation(Num::cbrt, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#naturalLogarithm()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> naturalLogarithm(final Indicator<Num> operand) {
        return unaryOperation(Num::naturalLogarithm, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#commonLogarithm()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> commonLogarithm(final Indicator<Num> operand) {
        return unaryOperation(Num::commonLogarithm, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#binaryLogarithm()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> binaryLogarithm(final Indicator<Num> operand) {
        return unaryOperation(Num::binaryLogarithm, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#abs()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> abs(final Indicator<Num> operand) {
        return unaryOperation(Num::abs, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#deg()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> deg(final Indicator<Num> operand) {
        return unaryOperation(Num::deg, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#rad()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> rad(final Indicator<Num> operand) {
        return unaryOperation(Num::rad, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#pi()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> pi(final Indicator<Num> operand) {
        return unaryOperation(Num::pi, operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#e()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> e(final Indicator<Num> operand) {
        return unaryOperation(Num::e, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#sine()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> sine(final Indicator<Num> operand) {
        return unaryOperation(Num::sine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#cosine()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> cosine(final Indicator<Num> operand) {
        return unaryOperation(Num::cosine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#tangent()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> tangent(final Indicator<Num> operand) {
        return unaryOperation(Num::tangent, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#inverseSine()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> inverseSine(final Indicator<Num> operand) {
        return unaryOperation(Num::inverseSine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#inverseCosine()} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> inverseCosine(final Indicator<Num> operand) {
        return unaryOperation(Num::inverseCosine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#inverseTangent()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> inverseTangent(final Indicator<Num> operand) {
        return unaryOperation(Num::inverseTangent, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#hyperbolicSine()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> hyperbolicSine(final Indicator<Num> operand) {
        return unaryOperation(Num::hyperbolicSine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#hyperbolicCosine()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> hyperbolicCosine(final Indicator<Num> operand) {
        return unaryOperation(Num::hyperbolicCosine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#hyperbolicTangent()} unary operation on the
     * given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> hyperbolicTangent(final Indicator<Num> operand) {
        return unaryOperation(Num::hyperbolicTangent, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#inverseHyperbolicSine()} unary operation on
     * the given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> inverseHyperbolicSine(final Indicator<Num> operand) {
        return unaryOperation(Num::inverseHyperbolicSine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#inverseHyperbolicCosine()} unary operation on
     * the given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> inverseHyperbolicCosine(final Indicator<Num> operand) {
        return unaryOperation(Num::inverseHyperbolicCosine, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#inverseHyperbolicTangent()} unary operation
     * on the given <code>operand</code>.
     *
     * @param operand the operand
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> inverseHyperbolicTangent(final Indicator<Num> operand) {
        return unaryOperation(Num::inverseHyperbolicTangent, operand);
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
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#precision(int)} unary operation on the given
     * <code>operand</code>.
     *
     * @param operand            the operand
     * @param significantFigures the significant figures
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> precision(final Indicator<Num> operand, final int significantFigures) {
        return unaryOperation(o -> o.precision(significantFigures), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#precision(int, RoundingMode)} unary operation
     * on the given <code>operand</code>.
     *
     * @param operand            the operand
     * @param significantFigures the significant figures
     * @param roundingMode       the {@link RoundingMode}
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> precision(final Indicator<Num> operand, final int significantFigures,
            final RoundingMode roundingMode) {
        return unaryOperation(o -> o.precision(significantFigures, roundingMode), operand);
    }

    /**
     * Creates a {@link Num} {@link Indicator} that invokes the {@link Num#precision(MathContext)} unary operation on
     * the given <code>operand</code>.
     *
     * @param operand     the operand
     * @param mathContext the {@link MathContext}
     *
     * @return the {@link Num} {@link Indicator}
     *
     * @see UnaryOperation
     */
    public static Indicator<Num> precision(final Indicator<Num> operand, final MathContext mathContext) {
        return unaryOperation(o -> o.precision(mathContext), operand);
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
