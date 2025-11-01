package p000X;

import android.os.SystemClock;
import android.util.Pair;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* renamed from: X.QiR */
/* loaded from: classes10.dex */
public final class C53909QiR {
    public long A00 = Long.MAX_VALUE;
    public long A01 = Long.MAX_VALUE;
    public long A02;
    public boolean A03;

    public static long A00(AbstractList abstractList, int i) {
        return ((Number) ((Pair) abstractList.get(i)).first).longValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00d2, code lost:
    
        if ((A00(r6, 1) - A00(r6, 0)) >= (A00(r6, 0) - r9)) goto L71;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static EnumC52162Pdq A01(long j, boolean z) {
        int i;
        int i2;
        Object obj;
        Object obj2;
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        long millis = timeUnit.toMillis(System.nanoTime());
        long millis2 = timeUnit.toMillis(SystemClock.elapsedRealtimeNanos());
        long jUptimeMillis = SystemClock.uptimeMillis();
        long millis3 = timeUnit.toMillis(j);
        long jAbs = Math.abs(jUptimeMillis - millis);
        if (millis2 != millis || jAbs >= 2) {
            ArrayList arrayListA0u = AnonymousClass001.A0u(3);
            AbstractC36437HSs.A1X(Long.valueOf(millis), EnumC52162Pdq.NANOTIME, arrayListA0u);
            Long lValueOf = Long.valueOf(millis2);
            EnumC52162Pdq enumC52162Pdq = EnumC52162Pdq.REALTIME;
            AbstractC36437HSs.A1X(lValueOf, enumC52162Pdq, arrayListA0u);
            if (jAbs >= 2) {
                AbstractC36437HSs.A1X(Long.valueOf(jUptimeMillis), EnumC52162Pdq.UPTIME, arrayListA0u);
            }
            Collections.sort(arrayListA0u, new C50913Ogt(11));
            if (A00(arrayListA0u, ECF.A06(arrayListA0u)) >= millis3) {
                if (arrayListA0u.size() == 2) {
                    i = 0;
                    i2 = 1;
                    if (A00(arrayListA0u, 0) >= millis3) {
                        obj = arrayListA0u.get(1);
                        if (AnonymousClass001.A07(((Pair) obj).first) - A00(arrayListA0u, i) >= A00(arrayListA0u, i) - millis3) {
                            obj2 = arrayListA0u.get(i);
                            return (EnumC52162Pdq) ((Pair) obj2).second;
                        }
                    }
                    obj2 = arrayListA0u.get(i2);
                    return (EnumC52162Pdq) ((Pair) obj2).second;
                }
                i = 1;
                if (A00(arrayListA0u, 1) < millis3) {
                    obj2 = arrayListA0u.get(2);
                    return (EnumC52162Pdq) ((Pair) obj2).second;
                }
                i2 = 0;
                if (A00(arrayListA0u, 0) < millis3) {
                    obj = arrayListA0u.get(2);
                    if (AnonymousClass001.A07(((Pair) obj).first) - A00(arrayListA0u, i) >= A00(arrayListA0u, i) - millis3) {
                    }
                } else if (millis3 <= A00(arrayListA0u, 0)) {
                }
            }
            if (z) {
                return enumC52162Pdq;
            }
        }
        return EnumC52162Pdq.NANOTIME;
    }

    public long A02(long j) {
        if (!this.A03) {
            long j2 = Long.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                long jNanoTime = System.nanoTime();
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                long jNanoTime2 = System.nanoTime();
                long j3 = jNanoTime2 - jNanoTime;
                if (i == 0 || j3 < j2) {
                    this.A02 = jElapsedRealtimeNanos - ((jNanoTime + jNanoTime2) >> 1);
                    j2 = j3;
                }
            }
            this.A03 = true;
        }
        return Math.abs(((float) (SystemClock.elapsedRealtimeNanos() - j)) / 1.0E9f) < 120.0f ? j - this.A02 : j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x002e, code lost:
    
        if (java.lang.Boolean.FALSE.equals(r22) != false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long A03(EnumC52162Pdq enumC52162Pdq, Boolean bool, Integer num, long j) {
        long j2;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 3) {
                if (!Boolean.TRUE.equals(bool)) {
                }
                long j3 = Long.MAX_VALUE;
                if (this.A00 == Long.MAX_VALUE) {
                    int i = 0;
                    do {
                        long jNanoTime = System.nanoTime();
                        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                        long jNanoTime2 = System.nanoTime();
                        long j4 = jNanoTime2 - jNanoTime;
                        if (i == 0 || j4 < j3) {
                            this.A00 = jElapsedRealtimeNanos - ((jNanoTime + jNanoTime2) >> 1);
                            j3 = j4;
                        }
                        i++;
                    } while (i < 3);
                }
                j2 = this.A00;
            } else if (iIntValue == 4) {
                if (enumC52162Pdq != null) {
                    int iOrdinal = enumC52162Pdq.ordinal();
                    if (iOrdinal == 0) {
                        long j32 = Long.MAX_VALUE;
                        if (this.A00 == Long.MAX_VALUE) {
                        }
                        j2 = this.A00;
                    } else {
                        if (iOrdinal != 1) {
                            if (iOrdinal != 2) {
                            }
                            return j;
                        }
                        j2 = this.A01;
                        long j5 = Long.MAX_VALUE;
                        if (j2 == Long.MAX_VALUE) {
                            int i2 = 0;
                            do {
                                long jNanoTime3 = System.nanoTime() / 1000000;
                                long jUptimeMillis = SystemClock.uptimeMillis();
                                long jNanoTime4 = System.nanoTime() / 1000000;
                                long j6 = jNanoTime4 - jNanoTime3;
                                if (i2 == 0 || j6 < j5) {
                                    long j7 = (jUptimeMillis - ((jNanoTime3 + jNanoTime4) >> 1)) * 1000000;
                                    this.A01 = j7;
                                    j2 = j7;
                                    j5 = j6;
                                }
                                i2++;
                            } while (i2 < 3);
                        }
                    }
                }
            }
            return j - j2;
        }
        return A02(j);
    }
}
