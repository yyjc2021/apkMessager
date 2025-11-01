package p000X;

import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.quicklog.QuickEventImpl;
import com.facebook.quicklog.QuickPerformanceLoggerGKs;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.1Gz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C28941Gz {
    public InterfaceC25060zl A00;
    public C1JX A01;
    public final AwakeTimeSinceBootClock A02;
    public final C1H1 A03;
    public final AtomicReference A04 = new AtomicReference();
    public final QuickPerformanceLoggerGKs A05;
    public final C28921Gw A06;
    public final C1FT A07;

    public C28941Gz(AwakeTimeSinceBootClock awakeTimeSinceBootClock, C28931Gy c28931Gy, QuickPerformanceLoggerGKs quickPerformanceLoggerGKs, C28921Gw c28921Gw, C1FT c1ft) {
        this.A02 = awakeTimeSinceBootClock;
        this.A05 = quickPerformanceLoggerGKs;
        this.A06 = c28921Gw;
        this.A07 = c1ft;
        this.A03 = new C1H1(c28931Gy);
    }

    public static long A00(int i, int i2) {
        return (i & KeyPairVersion.UINT32MAX) | (i2 << 32);
    }

    public static C1LP A01(C0FE c0fe, C28941Gz c28941Gz, int i, int i2, long j) {
        AbstractC28911Gu.A02("qpl.markersManager.getStartMetadata");
        try {
            C1JX c1jx = c28941Gz.A01;
            C1LP c1lp = null;
            if (c1jx != null && j != 0) {
                C31081Rc metadataGKs = c28941Gz.A05.getMetadataGKs();
                long jNowNanos = c0fe == null ? 0L : c28941Gz.A02.nowNanos();
                int[] iArr = C1JX.A0T;
                int i3 = 0;
                do {
                    int i4 = iArr[i3];
                    if ((j & (1 << (i4 - 1))) != 0 && metadataGKs != null) {
                        C4J1 c4j1A00 = c1jx.A00(i4);
                        if (c4j1A00.BWv(metadataGKs)) {
                            if (c1lp == null) {
                                c1lp = new C1LP();
                            }
                            c1lp.put(c4j1A00.B85(), c4j1A00.DBb(i, i2));
                            if (c0fe != null) {
                                long jNowNanos2 = c28941Gz.A02.nowNanos();
                                AnonymousClass001.A1J(c0fe.A0Q, i4);
                                C18N.A1R(c0fe.A0R, jNowNanos2 - jNowNanos);
                                jNowNanos = jNowNanos2;
                            }
                        }
                    }
                    i3++;
                } while (i3 < 28);
            }
            return c1lp;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    @NeverInline
    public static void A02(C0FE c0fe, C28941Gz c28941Gz) {
        c0fe.A03 = c28941Gz.A02.nowNanos();
    }

    @NeverInline
    public static void A03(C0FE c0fe, C28941Gz c28941Gz) {
        c0fe.A0N = true;
        c0fe.A05 = c28941Gz.A02.nowNanos();
    }

    @NeverInline
    public static void A04(C0FE c0fe, C28941Gz c28941Gz) {
        c0fe.A01 = c28941Gz.A02.nowNanos();
    }

    @NeverInline
    public static void A05(C0FE c0fe, C28941Gz c28941Gz) {
        c0fe.A0C = c28941Gz.A02.nowNanos();
    }

    @NeverInline
    public static void A06(C0FE c0fe, C28941Gz c28941Gz) {
        c0fe.A0B = c28941Gz.A02.nowNanos();
    }

    @NeverInline
    public static void A07(C0FE c0fe, C28941Gz c28941Gz) {
        c0fe.A04 = c28941Gz.A02.nowNanos();
    }

    public static void A08(C0FE c0fe, C1HQ c1hq, QuickEventImpl quickEventImpl, String str, String str2) {
        C29961Lp c29961Lp = quickEventImpl.A0X;
        c29961Lp.A00(c0fe);
        try {
            quickEventImpl.A8W(str, str2);
            c1hq.A01(c0fe, quickEventImpl);
            if (c0fe != null) {
                c0fe.A0N = true;
            }
        } finally {
            c29961Lp.A01(c0fe);
        }
    }

    public static void A09(C28941Gz c28941Gz, InterfaceC08480Fn interfaceC08480Fn, long j) {
        AbstractC28911Gu.A02("qpl.markersManager.stopDataProviders");
        try {
            C1JX c1jx = c28941Gz.A01;
            if (c1jx != null && j != 0) {
                C31081Rc metadataGKs = c28941Gz.A05.getMetadataGKs();
                int[] iArr = C1JX.A0T;
                int i = 0;
                do {
                    int i2 = iArr[i];
                    if (((1 << (i2 - 1)) & j) != 0 && metadataGKs != null) {
                        C4J1 c4j1A00 = c1jx.A00(i2);
                        if (c4j1A00.BWv(metadataGKs)) {
                            c4j1A00.DDB(interfaceC08480Fn != null ? interfaceC08480Fn.get(c4j1A00.B85()) : null);
                        }
                    }
                    i++;
                } while (i < 28);
            }
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    public static void A0A(QuickEventImpl quickEventImpl, TimeUnit timeUnit, long j, short s) {
        C29961Lp c29961Lp = quickEventImpl.A0X;
        c29961Lp.A00(null);
        try {
            quickEventImpl.A05 = timeUnit.toNanos(j) - quickEventImpl.A08;
            quickEventImpl.A0L = s;
        } finally {
            c29961Lp.A01(null);
        }
    }

    public static boolean A0B(QuickEventImpl quickEventImpl, long j) {
        int i;
        long jB10 = j - quickEventImpl.B10();
        C06R c06r = quickEventImpl.A0D;
        if (c06r != null && (i = c06r.A01) > 0) {
            jB10 -= TimeUnit.NANOSECONDS.toMillis(c06r.A03[i - 1]);
        }
        return jB10 > quickEventImpl.A0B;
    }

    public long A0C(C0FE c0fe, C06S c06s, C1HQ c1hq, String str, TimeUnit timeUnit, int i, int i2, int i3, int i4, long j, boolean z) {
        boolean z2;
        boolean z3;
        long jA00 = A00(i, i2);
        C1H1 c1h1 = this.A03;
        QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
        if (c0fe != null) {
            A02(c0fe, this);
        }
        if (quickEventImplA01 != null) {
            quickEventImplA01.A0X.A00(c0fe);
            try {
                long nanos = timeUnit.toNanos(j) - quickEventImplA01.A08;
                long j2 = quickEventImplA01.A06;
                int i5 = quickEventImplA01.A04;
                if (c0fe != null) {
                    A05(c0fe, this);
                }
                if (j2 == 0 || i4 == 0) {
                    z2 = true;
                    quickEventImplA01.A02(c06s, null, str, TimeUnit.NANOSECONDS, i3, nanos);
                    if (c0fe != null) {
                        c0fe.A0A = this.A02.nowNanos();
                    }
                    c1hq.A00(c0fe, c06s, quickEventImplA01, str, i3, timeUnit.toMillis(j), timeUnit.toNanos(j), z);
                    if (c0fe != null) {
                        c0fe.A05 = this.A02.nowNanos();
                    }
                    z3 = false;
                } else {
                    z2 = true;
                    z3 = true;
                }
                if (c0fe != null) {
                    c0fe.A0N = z2;
                }
                if (z3) {
                    C1LP c1lpA0E = A0E(c0fe, i, i2, j2);
                    QuickEventImpl quickEventImplA012 = c1h1.A01(jA00);
                    if (quickEventImplA012 != null) {
                        quickEventImplA012.A0X.A00(c0fe);
                        try {
                            if (quickEventImplA012.A04 == i5 && C1H1.A00(c1hq, quickEventImplA012)) {
                                quickEventImplA012.A02(c06s, c1lpA0E, str, TimeUnit.NANOSECONDS, i3, nanos);
                                c1hq.A00(c0fe, c06s, quickEventImplA012, str, i3, timeUnit.toMillis(j), timeUnit.toNanos(j), z);
                            }
                        } finally {
                        }
                    }
                }
                return nanos;
            } finally {
            }
        }
        return 0L;
    }

    public QuickEventImpl A0D(C1HQ c1hq, TimeUnit timeUnit, int i, int i2, long j) {
        QuickEventImpl quickEventImplA02 = this.A03.A02(A00(i, i2));
        if (quickEventImplA02 != null) {
            C29961Lp c29961Lp = quickEventImplA02.A0X;
            c29961Lp.A00(null);
            try {
                InterfaceC08480Fn interfaceC08480Fn = quickEventImplA02.A0G;
                if (interfaceC08480Fn != null) {
                    A09(this, interfaceC08480Fn, quickEventImplA02.A06);
                }
                quickEventImplA02.A07 = timeUnit.toNanos(j);
                C1HR c1hr = c1hq.A04;
                if (c1hr != null) {
                    C1HR.A00(null, quickEventImplA02, c1hr, 4);
                }
            } finally {
                c29961Lp.A01(null);
            }
        }
        return quickEventImplA02;
    }

    public C1LP A0E(C0FE c0fe, int i, int i2, long j) {
        C1LP c1lp;
        AbstractC28911Gu.A02("qpl.markersManager.getStopMetadata");
        try {
            C1JX c1jx = this.A01;
            if (c1jx == null || j == 0) {
                c1lp = null;
            } else {
                c1lp = new C1LP();
                long jNowNanos = c0fe == null ? 0L : this.A02.nowNanos();
                int[] iArr = C1JX.A0T;
                int i3 = 0;
                do {
                    int i4 = iArr[i3];
                    C31081Rc metadataGKs = this.A05.getMetadataGKs();
                    if ((j & (1 << (i4 - 1))) != 0 && metadataGKs != null) {
                        C4J1 c4j1A00 = c1jx.A00(i4);
                        if (c4j1A00.BWv(metadataGKs)) {
                            c1lp.put(c4j1A00.B85(), c4j1A00.DBD(i, i2));
                            if (c0fe != null) {
                                long jNowNanos2 = this.A02.nowNanos();
                                AnonymousClass001.A1J(c0fe.A0Q, i4);
                                C18N.A1R(c0fe.A0R, jNowNanos2 - jNowNanos);
                                jNowNanos = jNowNanos2;
                            }
                        }
                    }
                    i3++;
                } while (i3 < 28);
            }
            return c1lp;
        } finally {
            AbstractC28911Gu.A00();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ArrayList A0F(int i) {
        C063105o c063105o;
        AbstractC28911Gu.A02("qpl.markersManager.getInstanceOfMarker");
        ArrayList arrayList = new ArrayList();
        try {
            C1H1 c1h1 = this.A03;
            AbstractC28911Gu.A02("qpl.activeTraces.forEachOpenTrace");
            for (QuickEventImpl quickEventImpl : c1h1.A00.A00.values()) {
                try {
                    C29961Lp c29961Lp = quickEventImpl.A0X;
                    c29961Lp.A00(null);
                    if (quickEventImpl.getMarkerId() == i || ((c063105o = quickEventImpl.A0E) != null && c063105o.A00 == i)) {
                        arrayList.add(Integer.valueOf(quickEventImpl.A02));
                    }
                    c29961Lp.A01(null);
                } finally {
                }
            }
            AbstractC28911Gu.A00();
            return arrayList;
        } finally {
        }
    }

    public void A0G(C0FE c0fe, C06S c06s, C1HQ c1hq, QuickEventImpl quickEventImpl, String str, TimeUnit timeUnit, int i, int i2, long j, boolean z) {
        boolean z2;
        C29961Lp c29961Lp = quickEventImpl.A0X;
        c29961Lp.A00(c0fe);
        try {
            long nanos = timeUnit.toNanos(j) - quickEventImpl.A08;
            long j2 = quickEventImpl.A06;
            boolean z3 = true;
            if (j2 == 0 || i2 == 0) {
                quickEventImpl.A02(c06s, null, str, TimeUnit.NANOSECONDS, i, nanos);
                z2 = true;
                c1hq.A00(c0fe, c06s, quickEventImpl, str, i, timeUnit.toMillis(j), timeUnit.toNanos(j), z);
                z3 = false;
            } else {
                z2 = true;
            }
            if (c0fe != null) {
                c0fe.A0N = z2;
            }
            if (z3) {
                C1LP c1lpA0E = A0E(c0fe, quickEventImpl.mMarkerId, quickEventImpl.A02, j2);
                c29961Lp.A00(c0fe);
                quickEventImpl.A02(c06s, c1lpA0E, str, TimeUnit.NANOSECONDS, i, nanos);
                c1hq.A00(c0fe, c06s, quickEventImpl, str, i, timeUnit.toMillis(j), timeUnit.toNanos(j), z);
            }
        } finally {
            c29961Lp.A01(c0fe);
        }
    }

    public void A0H(C0FE c0fe, C1HQ c1hq, String str, int i, int i2, int i3) {
        long jA00 = A00(i, i2);
        C1H1 c1h1 = this.A03;
        if (!c1h1.A04(c1hq, jA00)) {
            if (c0fe != null) {
                A07(c0fe, this);
                return;
            }
            return;
        }
        if (c0fe != null) {
            A02(c0fe, this);
        }
        QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
        if (quickEventImplA01 == null) {
            if (c0fe != null) {
                A06(c0fe, this);
                return;
            }
            return;
        }
        C29961Lp c29961Lp = quickEventImplA01.A0X;
        c29961Lp.A00(c0fe);
        try {
            if (C1H1.A00(c1hq, quickEventImplA01)) {
                if (c0fe != null) {
                    A05(c0fe, this);
                }
                quickEventImplA01.A04(str, i3);
                if (c0fe != null) {
                    A04(c0fe, this);
                }
                c1hq.A01(c0fe, quickEventImplA01);
                if (c0fe != null) {
                    A03(c0fe, this);
                }
            }
        } finally {
            c29961Lp.A01(c0fe);
        }
    }

    public void A0I(C0FE c0fe, C1HQ c1hq, String str, String str2, int i, int i2) {
        long jA00 = A00(i, i2);
        C1H1 c1h1 = this.A03;
        if (!c1h1.A04(c1hq, jA00)) {
            if (c0fe != null) {
                A07(c0fe, this);
                return;
            }
            return;
        }
        if (c0fe != null) {
            A02(c0fe, this);
        }
        QuickEventImpl quickEventImplA01 = c1h1.A01(jA00);
        if (quickEventImplA01 == null) {
            if (c0fe != null) {
                A06(c0fe, this);
                return;
            }
            return;
        }
        C29961Lp c29961Lp = quickEventImplA01.A0X;
        c29961Lp.A00(c0fe);
        try {
            if (C1H1.A00(c1hq, quickEventImplA01)) {
                if (c0fe != null) {
                    A05(c0fe, this);
                }
                quickEventImplA01.A8W(str, str2);
                if (c0fe != null) {
                    A04(c0fe, this);
                }
                c1hq.A01(c0fe, quickEventImplA01);
                if (c0fe != null) {
                    A03(c0fe, this);
                }
            }
        } finally {
            c29961Lp.A01(c0fe);
        }
    }

    public void A0J(C1HQ c1hq, int i) {
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = this.A02;
        QuickEventImpl quickEventImplA00 = QuickEventImpl.A00(awakeTimeSinceBootClock, TimeUnit.NANOSECONDS, 36315086, 0, 0, 0, awakeTimeSinceBootClock.nowNanos(), true, false);
        quickEventImplA00.A04("original_marker_id", i);
        C29961Lp c29961Lp = quickEventImplA00.A0X;
        c29961Lp.A00(null);
        try {
            C1HR c1hr = c1hq.A04;
            if (c1hr != null) {
                C1HR.A00(null, quickEventImplA00, c1hr, 6);
            }
        } finally {
            c29961Lp.A01(null);
        }
    }

    public void A0K(C1HQ c1hq, String str, int i, int i2) {
        QuickEventImpl quickEventImplA01;
        long jA00 = A00(i, i2);
        C1H1 c1h1 = this.A03;
        if (!c1h1.A04(c1hq, jA00) || (quickEventImplA01 = c1h1.A01(jA00)) == null) {
            return;
        }
        try {
            C29961Lp c29961Lp = quickEventImplA01.A0X;
            c29961Lp.A00(null);
            if (C1H1.A00(c1hq, quickEventImplA01)) {
                quickEventImplA01.A0Y.add(str);
            }
            c29961Lp.A01(null);
        } catch (Throwable th) {
            quickEventImplA01.A0X.A01(null);
            throw th;
        }
    }
}
