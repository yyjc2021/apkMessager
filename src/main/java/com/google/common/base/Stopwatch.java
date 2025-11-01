package com.google.common.base;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36437HSs;
import p000X.MDp;

/* loaded from: classes2.dex */
public final class Stopwatch {
    public boolean isRunning;
    public long startTick;
    public final Ticker ticker = Ticker.SYSTEM_TICKER;

    /* renamed from: com.google.common.base.Stopwatch$1 */
    /* loaded from: classes10.dex */
    public abstract /* synthetic */ class AbstractC04051 {
        public static final /* synthetic */ int[] $SwitchMap$java$util$concurrent$TimeUnit;

        static {
            int[] iArr = new int[TimeUnit.values().length];
            $SwitchMap$java$util$concurrent$TimeUnit = iArr;
            try {
                AbstractC36437HSs.A1T(TimeUnit.NANOSECONDS, iArr);
            } catch (NoSuchFieldError unused) {
            }
            try {
                AbstractC36437HSs.A1U(TimeUnit.MICROSECONDS, iArr);
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TimeUnit.MILLISECONDS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TimeUnit.SECONDS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TimeUnit.MINUTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TimeUnit.HOURS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[TimeUnit.DAYS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[PHI: r6
      0x004e: PHI (r6v1 java.util.concurrent.TimeUnit) = 
      (r6v0 java.util.concurrent.TimeUnit)
      (r6v2 java.util.concurrent.TimeUnit)
      (r6v3 java.util.concurrent.TimeUnit)
      (r6v4 java.util.concurrent.TimeUnit)
      (r6v5 java.util.concurrent.TimeUnit)
      (r6v6 java.util.concurrent.TimeUnit)
     binds: [B:6:0x0019, B:8:0x0023, B:10:0x002d, B:12:0x0037, B:14:0x0041, B:16:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        TimeUnit timeUnit;
        String str;
        long j = this.isRunning ? this.ticker.read() - this.startTick : 0L;
        TimeUnit timeUnit2 = TimeUnit.DAYS;
        TimeUnit timeUnit3 = TimeUnit.NANOSECONDS;
        if (timeUnit2.convert(j, timeUnit3) <= 0) {
            timeUnit2 = TimeUnit.HOURS;
            if (timeUnit2.convert(j, timeUnit3) <= 0) {
                timeUnit2 = TimeUnit.MINUTES;
                if (timeUnit2.convert(j, timeUnit3) <= 0) {
                    timeUnit2 = TimeUnit.SECONDS;
                    if (timeUnit2.convert(j, timeUnit3) <= 0) {
                        timeUnit2 = TimeUnit.MILLISECONDS;
                        if (timeUnit2.convert(j, timeUnit3) <= 0) {
                            timeUnit2 = TimeUnit.MICROSECONDS;
                            timeUnit = timeUnit3;
                            if (timeUnit2.convert(j, timeUnit3) > 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(j / timeUnit3.convert(1L, timeUnit)));
        switch (AbstractC04051.$SwitchMap$java$util$concurrent$TimeUnit[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "\u03bcs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = MDp.__redex_internal_original_name;
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return AbstractC10760Rg.A0k(str2, " ", str);
    }
}
