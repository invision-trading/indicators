# Indicators

[![Maven Central](https://img.shields.io/badge/Maven_Central-2.0.0-blue?logo=apachemaven)](https://central.sonatype.com/artifact/trade.invision/indicators)
[![Javadoc](https://img.shields.io/badge/javadoc-2.0.0-brightgreen)](https://javadoc.io/doc/trade.invision/indicators)
[![Codecov](https://codecov.io/gh/invision-trading/indicators/graph/badge.svg?token=16FOJ9QJPR)](https://codecov.io/gh/invision-trading/indicators)
[![Java Version](https://img.shields.io/badge/Java_Version-25-orange?logo=java)](https://openjdk.org/projects/jdk/25)
[![License](https://img.shields.io/badge/license-MIT-green)](https://github.com/invision-trading/indicators/blob/main/LICENSE.txt)

A Java library that provides a variety of technical [indicators](https://www.investopedia.com/terms/i/indicator.asp) for
time series data, such as [OHLC bars](https://www.investopedia.com/terms/c/candlestick.asp).

## Installation

For `build.gradle.kts`:

```kotlin
implementation("trade.invision", "indicators", "2.0.0")
```

For `build.gradle`:

```groovy
implementation group: 'trade.invision', name: 'indicators', version: '2.0.0'
```

For `pom.xml`:

```xml
<dependency>
    <groupId>trade.invision</groupId>
    <artifactId>indicators</artifactId>
    <version>2.0.0</version>
</dependency>
```

## Usage

There are two base classes in this library to be aware of:
[`Series`](src/main/java/trade/invision/indicators/series/Series.java) and
[`Indicator`](src/main/java/trade/invision/indicators/indicators/Indicator.java).

`Series` is a class that provides a simple interface for storing and retrieving values from a series. Values
can only be added to the `Series`, except for the last value, which can be replaced with a new value. When the
number of values stored in the `Series` exceed a configurable maximum upon adding a new value, then values at
the beginning of the `Series` are removed. This emulates the behavior of a bar/candlestick chart that displays
historical bars along with a continuously-updating end bar that reflects live trade data. There are two types of
`Series` this library provides: [`BarSeries`](src/main/java/trade/invision/indicators/series/bar/BarSeries.java)
(for a series of [`Bars`](src/main/java/trade/invision/indicators/series/bar/Bar.java)) and
[`NumSeries`](src/main/java/trade/invision/indicators/series/num/NumSeries.java) (for a series of
[`NumDatapoints`](src/main/java/trade/invision/indicators/series/num/NumDatapoint.java)).

`Indicator` is an abstract class for performing calculations on a `Series` or another `Indicator`, with optional result
caching. An `Indicator` will implement some formula/algorithm and provide the result of the calculation at a given
index. Some `Indicator` implementations and consumer access patterns may retrieve calculated results at
previously-calculated indices. So, in order to prevent redundantly recalculating the results at the same `index`, the
`Indicator` can cache its results in memory, with the cache size being the same as the `Series` maximum length. Result
caching is disabled by default since the typical access pattern is to continually calculate the `Indicator` value at the
end index of a `Series` and perform some action based on that result. The cache should be enabled when consumers of an
`Indicator` use the calculated values of non-ending indices, as opposed to only using the calculated value of the end
index. `Indicator` implementations that utilize recursion should extend
[`RecursiveIndicator`](src/main/java/trade/invision/indicators/indicators/RecursiveIndicator.java), which forces caching
and prevents
[`StackOverflowError`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/StackOverflowError.html)
exceptions. Typically, an `Indicator` will be one of the following three types:
[`Num`](https://javadoc.io/doc/trade.invision/num/latest/trade/invision/num/Num.html) (decimal number),
[`Boolean`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/lang/Boolean.html) (`true`/`false`), or
[`Instant`](https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/time/Instant.html) (timestamp). Each
`Indicator` implementation provides a public static method for consumers to acquire an instance reference to the
`Indicator`, as the constructor for `Indicator` implementations is `protected` and cannot be instantiated directly. 

Check out the [Javadoc](https://javadoc.io/doc/trade.invision/indicators) for all classes and method signatures, but
here's a simple example:

<details>
  <summary>Imports</summary>

  ```java
  import trade.invision.indicators.series.bar.Bar;
  import trade.invision.indicators.series.bar.BarSeries;

  import static java.lang.Long.parseLong;
  import static java.time.Instant.ofEpochMilli;
  import static java.time.temporal.ChronoUnit.DAYS;
  import static trade.invision.indicators.indicators.bar.Close.close;
  import static trade.invision.indicators.indicators.barprice.Hlc3.hlc3;
  import static trade.invision.indicators.indicators.barprice.Ohlc4.ohlc4;
  import static trade.invision.indicators.indicators.bullishbearish.global.GlobalBullishPercentage.globalBullishPercentage;
  import static trade.invision.indicators.indicators.crossed.CrossedDown.crossedDown;
  import static trade.invision.indicators.indicators.crossed.CrossedUp.crossedUp;
  import static trade.invision.indicators.indicators.movingaverage.MovingAverageSupplier.wellesWilder;
  import static trade.invision.indicators.indicators.movingaverage.simple.SimpleMovingAverage.simpleMovingAverage;
  import static trade.invision.indicators.indicators.relativestrengthindex.RelativeStrengthIndex.relativeStrengthIndex;
  import static trade.invision.indicators.indicators.statistical.StandardDeviation.standardDeviation;
  ```
</details>

```java
final var barSeries = new BarSeries(20); // Store a maximum of 20 bars in memory
// AAPL 1D bar data from 2025-01-01 to 2025-02-01
for (final var barDataLine : """
        55090731,248.93,243.85,249.1,241.8201,1735794000000,685447
        40244114,243.36,243.36,244.18,241.89,1735880400000,493786
        45045571,244.31,245,247.33,243.2,1736139600000,493920
        40855960,242.98,242.21,245.55,241.35,1736226000000,462887
        37613940,241.92,242.7,243.7123,240.05,1736312400000,406915
        61705156,240.01,236.85,240.16,233,1736485200000,685975
        49630725,233.53,234.4,234.67,229.72,1736744400000,561231
        39433494,234.75,233.28,236.12,232.472,1736830800000,436332
        39822169,234.635,237.87,238.96,234.43,1736917200000,418803
        71752652,237.35,228.26,238.01,228.03,1737003600000,786111
        67849101,232.115,229.98,232.29,228.48,1737090000000,579300
        98070429,224,222.64,224.42,219.38,1737435600000,1220197
        64126500,219.79,223.83,224.12,219.79,1737522000000,683037
        60234760,224.74,223.66,227.03,222.3,1737608400000,619806
        54697907,224.78,222.78,225.63,221.41,1737694800000,579473
        94863418,224.02,229.86,232.15,223.98,1737954000000,1008209
        75682044,230.85,238.26,240.19,230.81,1738040400000,788816
        45475767,234.12,239.36,239.855,234.01,1738126800000,515212
        55658279,238.665,237.59,240.79,237.21,1738213200000,636380
        101071628,247.19,236,247.19,233.44,1738299600000,936709
        """.split("\n")) {
    final var barDataCsv = barDataLine.trim().split(",");
    final var start = ofEpochMilli(parseLong(barDataCsv[5]));
    final var end = start.plus(1, DAYS);
    final var numFactory = barSeries.getNumFactory();
    final var open = numFactory.of(barDataCsv[1]);
    final var high = numFactory.of(barDataCsv[3]);
    final var low = numFactory.of(barDataCsv[4]);
    final var close = numFactory.of(barDataCsv[2]);
    final var volume = numFactory.of(barDataCsv[0]);
    final var tradeCount = numFactory.of(barDataCsv[6]);
    final var bar = new Bar(start, end, open, high, low, close, volume, tradeCount);
    barSeries.add(bar);
    System.out.println("Added bar: " + bar);
}

// Calculate the Simple Moving Average (SMA) using the bar average price
final var simpleMovingAverage12 = simpleMovingAverage(ohlc4(barSeries), 12);
for (var index = barSeries.getStartIndex(); index <= barSeries.getEndIndex(); index++) {
    System.out.printf("OHLC4 12 SMA at %d: %s\n", index, simpleMovingAverage12.getValue(index));
}

// Calculate the Standard Deviation (stddev) using the bar typical price
final var standardDeviation5 = standardDeviation(hlc3(barSeries), 5, false);
for (var index = barSeries.getStartIndex(); index <= barSeries.getEndIndex(); index++) {
    System.out.printf("HLC3 5 STDDEV at %d: %s\n", index, standardDeviation5.getValue(index));
}

// Calculate the Relative Strength Index (RSI) using the bar close price and Welles Wilder Moving Average (WWMA)
final var close = close(barSeries);
final var relativeStrengthIndex10 = relativeStrengthIndex(close, 10, wellesWilder());
for (var index = barSeries.getStartIndex(); index <= barSeries.getEndIndex(); index++) {
    System.out.printf("C 10 RSI at %d: %s\n", index, relativeStrengthIndex10.getValue(index));
}

// Calculate the percentage of bullish bars
final var globalBullishPercentage = globalBullishPercentage(barSeries);
for (var index = barSeries.getStartIndex(); index <= barSeries.getEndIndex(); index++) {
    System.out.printf("Bullish percentage at %d: %s%%\n", index,
            globalBullishPercentage.getValue(index).multiply(100).round());
}

// Calculate SMA positive crossovers with bar close price
final var crossedUp = crossedUp(simpleMovingAverage12, close);
for (var index = barSeries.getStartIndex(); index <= barSeries.getEndIndex(); index++) {
    System.out.printf("OHLC4 12 SMA crossed up C at %d: %s\n", index, crossedUp.getValue(index));
}

// Calculate SMA negative crossovers with bar close price
final var crossedDown = crossedDown(simpleMovingAverage12, close);
for (var index = barSeries.getStartIndex(); index <= barSeries.getEndIndex(); index++) {
    System.out.printf("OHLC4 12 SMA crossed down C at %d: %s\n", index, crossedDown.getValue(index));
}
```

## Acknowledgement

This library was inspired by the excellent [ta4j](https://github.com/ta4j/ta4j) library. There are several improvements
and additions that this library provides:

- Usage of improved `Num` interface via the [Num](https://github.com/invision-trading/num) library.
- Configurable `Indicator` result caching.
- `Indicator` instance caching.
- Several optimizations to reduce memory consumption and improve execution time for common access patterns (e.g.
  consecutive indices, identical indices, caching and reusing `Indicator` instances with identical configurations).
- Configurable moving average types for `Indicator` implementations that utilize moving averages.
- Configurable epsilon per `Series`.
- Generic `Series` interface, allowing for `NumSeries` and such.
- Documentation improvements.
- Improved package structure.
- Several more helper/utility `Indicator` implementations.

## Contributing

Contributions are welcome. Use existing `Indicator` class implementations as a reference for new implementations. A few
guidelines for creating `Indicator` class implementations are as follows:

- There should only be one constructor and it should use the `protected` access modifier.
- Create public static methods for consumers to use for instantiation or retrieval from a weak-valued instance cache.
  The method name should be the full indicator name. Do not use acronyms.
- All implementations should implement a weak-valued instance cache, except for implementations that are subclasses of
  `CachelessIndicator` or `Num`/`Boolean`/`Instant` operations (e.g. `UnaryOperation`, `BinaryOperation`, and
  `TernaryOperation`).
- The class Javadoc should include an `@see` website reference for the indicator formula/algorithm.
- Avoid declarative calculations via the `UnaryOperation`, `BinaryOperation`, or `TernaryOperation` indicators. Prefer
  to imperatively calculate results in the `calculate` method.
- Avoid creating anonymous `Indicator` instances.
- Prefer to use `Num`, `Boolean`, or `Instant` as the type for the `Indicator`. Use `Num` even in cases where an
  `Indicator` only uses integer values. This greatly improves interoperability between `Indicator` implementations and
  is more convenient.

## Maintained by Invision

This project is maintained by [Invision](https://invision.trade). Invision enables you to automate and test your
investment and trading strategies across billions of data points in seconds using quantitative finance and algorithmic
trading programs you build on our code or no-code platform.
