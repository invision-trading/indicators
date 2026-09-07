package trade.invision.indicators.series.bar;

import com.google.errorprone.annotations.Immutable;
import lombok.Builder;
import lombok.Value;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import trade.invision.num.Num;

import java.time.Duration;
import java.time.Instant;
import java.time.temporal.Temporal;

import static java.time.Duration.between;
import static trade.invision.num.DoubleNum.doubleNum;

/**
 * {@link Bar} represents the price data of an instrument within a span of time. A {@link Bar} may also be referred to
 * as a "candlestick" or "OHLC" (Open, High, Low, Close).
 *
 * @see <a href="https://www.investopedia.com/terms/c/candlestick.asp">Investopedia</a>
 */
@Value @Builder(toBuilder = true)
@Immutable
@NullMarked
public class Bar {

    // Instead of using `Num.getFactory().of(1)`, which may superfluously create `Num` objects, use `doubleNum(1)` since
    // `Num` operations will always use the more precise `Num` implementation anyway
    private static final Num ONE = doubleNum(1);

    /**
     * The start {@link Instant} of this {@link Bar} (inclusive).
     */
    Instant start;
    /**
     * The end {@link Instant} of this {@link Bar} (exclusive).
     */
    Instant end;
    Num open;
    Num high;
    Num low;
    Num close;
    Num volume;
    Num tradeCount;

    /**
     * Calls {@link #Bar(Instant, Duration, Num, Num, Num, Num, Num, Num)} with OHLC set to <code>tracePrice</code>.
     */
    public Bar(final Instant start, final Duration duration, final Num tradePrice, final @Nullable Num tradeVolume,
            final @Nullable Num tradeCount) {
        this(start, duration, tradePrice, tradePrice, tradePrice, tradePrice, tradeVolume, tradeCount);
    }

    /**
     * Calls {@link #Bar(Instant, Instant, Num, Num, Num, Num, Num, Num)} with <code>end</code> set to
     * <code>start</code> {@link Duration#plus(Duration)}.
     */
    public Bar(final Instant start, final Duration duration, final Num open, final Num high, final Num low,
            final Num close, final @Nullable Num volume, final @Nullable Num tradeCount) {
        this(start, start.plus(duration), open, high, low, close, volume, tradeCount);
    }

    /**
     * Calls {@link #Bar(Instant, Instant, Num, Num, Num, Num, Num, Num)} with OHLC set to <code>tracePrice</code>.
     */
    public Bar(final Instant start, final Instant end, final Num tradePrice, final @Nullable Num tradeVolume,
            final @Nullable Num tradeCount) {
        this(start, end, tradePrice, tradePrice, tradePrice, tradePrice, tradeVolume, tradeCount);
    }

    /**
     * Instantiates a new {@link Bar}.
     *
     * @param start      the {@link #getStart()}
     * @param end        the {@link #getEnd()}
     * @param open       the open {@link Num}
     * @param high       the high {@link Num}
     * @param low        the low {@link Num}
     * @param close      the close {@link Num}
     * @param volume     the volume {@link Num}, or <code>null</code> for <code>1</code>
     * @param tradeCount the trade count {@link Num}, or <code>null</code> for <code>1</code>
     */
    public Bar(final Instant start, final Instant end, final Num open, final Num high, final Num low, final Num close,
            final @Nullable Num volume, final @Nullable Num tradeCount) {
        this.start = start;
        this.end = end;
        this.open = open;
        this.high = high;
        this.low = low;
        this.close = close;
        this.volume = volume != null ? volume : ONE;
        this.tradeCount = tradeCount != null ? tradeCount : ONE;
    }

    /**
     * Gets the {@link Duration} (period) of this {@link Bar}.
     *
     * @return {@link Duration#between(Temporal, Temporal)} {@link #getStart()} {@link #getEnd()}
     */
    public Duration getDuration() {
        return between(start, end);
    }

    /**
     * Calls {@link #addTrade(Num, Num)} with <code>volume</code> set to <code>null</code>.
     */
    public Bar addPrice(final Num price) {
        return addTrade(price, null);
    }

    /**
     * Creates a new {@link Bar} from this {@link Bar} with the new trade data.
     *
     * @param price  the price {@link Num}
     * @param volume the volume {@link Num}, or <code>null</code> to not update {@link #getVolume()}
     *
     * @return the new {@link Bar}
     */
    public Bar addTrade(final Num price, final @Nullable Num volume) {
        return new Bar(start, end,
                open, high.max(price), low.min(price), price,
                volume == null ? this.volume : this.volume.add(volume), tradeCount.increment());
    }

    /**
     * Creates a new {@link Bar} by aggregating this {@link Bar} and the given {@link Bar}.
     *
     * @param bar the {@link Bar}
     *
     * @return the new {@link Bar}
     */
    public Bar aggregate(final Bar bar) {
        final var thisStart = !start.isAfter(bar.start);
        final var otherEnd = !bar.end.isBefore(end);
        return new Bar(thisStart ? start : bar.start, otherEnd ? bar.end : end,
                thisStart ? open : bar.open, high.max(bar.high), low.min(bar.low), otherEnd ? bar.close : close,
                volume.add(bar.volume), tradeCount.add(bar.tradeCount));
    }

    /**
     * Checks if the given {@link Instant} is contained within {@link #getStart()} (inclusive) and {@link #getEnd()}
     * (exclusive).
     *
     * @param instant the {@link Instant}
     *
     * @return <code>true</code> if contained, <code>false</code> otherwise
     */
    public boolean containsInstant(final Instant instant) {
        return !instant.isBefore(start) && instant.isBefore(end);
    }

    /**
     * Checks if the given {@link Bar} {@link #getStart()} (inclusive) is {@link #containsInstant(Instant)} of this
     * {@link Bar} or if the given {@link Bar} {@link #getEnd()} (exclusive) is {@link #containsInstant(Instant)} of
     * this {@link Bar}.
     *
     * @param bar a {@link Bar}
     *
     * @return <code>true</code> if overlaps, <code>false</code> otherwise
     */
    public boolean overlaps(final Bar bar) {
        return containsInstant(bar.start) || containsInstant(bar.end);
    }

    /**
     * Checks if {@link #getClose()} is greater than {@link #getOpen()}.
     *
     * @return <code>true</code> if bullish, <code>false</code> otherwise
     */
    public boolean isBullish() {
        return close.isGreaterThan(open);
    }

    /**
     * Checks if {@link #getClose()} is less than {@link #getOpen()}.
     *
     * @return <code>true</code> if bearish, <code>false</code> otherwise
     */
    public boolean isBearish() {
        return close.isLessThan(open);
    }
}
