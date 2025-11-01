package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.6L3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6L3 {
    public final long A00;
    public final long A01;
    public final long A02;
    public final long A03;
    public final long A04;
    public final C115755cT A05;
    public final C115295bc A06;
    public final Integer A07;
    public final AtomicBoolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final AtomicBoolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C6L3(C115755cT c115755cT, C115295bc c115295bc, Integer num, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, int i, int i2, int i3, int i4, int i5, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A09 = z;
        this.A06 = c115295bc;
        this.A08 = atomicBoolean;
        this.A0C = atomicBoolean2;
        this.A0A = z2;
        this.A03 = i * 1000;
        this.A02 = i2 * 1000;
        this.A04 = i3 * 1000;
        this.A01 = i4 * 1000;
        this.A00 = i5 * 1000;
        this.A07 = num;
        this.A05 = c115755cT;
        this.A0E = z3;
        this.A0D = z4;
        this.A0B = z5;
    }

    public static long A00(C6L3 c6l3, long j, boolean z) {
        int i;
        int iA01;
        float f;
        C115755cT c115755cT;
        C115295bc c115295bc = c6l3.A06;
        if (c115295bc == null || c6l3.A09) {
            return 0L;
        }
        try {
            AbstractC115865ce.A01("getIntentBasedLowWatermarkUs");
            if (z) {
                i = c115295bc.wifiMinLowWaterMarkMs;
                iA01 = (!c6l3.A0E || (c115755cT = c6l3.A05) == null) ? c115295bc.wifiMaxLowWaterMarkMs : C115755cT.A01(c115755cT, 10);
                f = c115295bc.wifiLowWaterMarkMultiplier;
            } else {
                C115755cT c115755cT2 = c6l3.A05;
                if (c115755cT2 != null && c115755cT2.A02 && c115295bc.enableTuningOnCellExcellent) {
                    i = c115295bc.cellExcellentMinLowWaterMarkMs;
                    iA01 = c115295bc.cellExcellentMaxLowWaterMarkMs;
                    f = c115295bc.cellExcellentLowWaterMarkMultiplier;
                } else {
                    i = c115295bc.cellMinLowWaterMarkMs;
                    iA01 = (!c6l3.A0D || c115755cT2 == null) ? c115295bc.cellMaxLowWaterMarkMs : C115755cT.A01(c115755cT2, 11);
                    f = c115295bc.cellLowWaterMarkMultiplier;
                }
            }
            float f2 = 1.0f;
            Integer num = c6l3.A07;
            if (num == C0RG.A01) {
                f2 = c115295bc.waterMarkLowMultiplier;
            } else if (num == C0RG.A0C) {
                f2 = c115295bc.waterMarkHighMultiplier;
            }
            return (long) (f2 * Math.min((i * 1000) + (f * j), iA01 * 1000));
        } finally {
            AbstractC115865ce.A00();
        }
    }

    public static boolean A01(C6L3 c6l3) {
        AtomicBoolean atomicBoolean;
        return c6l3.A0A && (atomicBoolean = c6l3.A0C) != null && atomicBoolean.get();
    }

    public C6L3() {
        this(null, null, C0RG.A00, new AtomicBoolean(false), new AtomicBoolean(false), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, -1, 15000, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS, false, false, false, false, false);
    }
}
