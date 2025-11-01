package p000X;

import java.util.concurrent.TimeUnit;

/* renamed from: X.NNh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC48721NNh {
    public static void A00(OY0 oy0, String str) {
        C24750yX.A0G(str, 1);
        oy0.B8G().markerPoint(oy0.getMarkerId(), oy0.Atq(), str, null, System.nanoTime(), TimeUnit.NANOSECONDS);
    }

    public static void A01(OY0 oy0, String str, long j) {
        oy0.B8G().markerPoint(oy0.getMarkerId(), oy0.Atq(), str, null, j, TimeUnit.NANOSECONDS);
    }

    public static void A02(OY0 oy0, String str, StringBuilder sb, long j) {
        sb.setLength(str.length());
        sb.append("_end");
        A00(oy0, sb.toString());
        C0CT.A00(j, 617455615);
    }

    public static void A03(OY0 oy0, StringBuilder sb) {
        sb.append("_start");
        A00(oy0, sb.toString());
    }

    public static void A04(OY0 oy0, short s) {
        oy0.B8G().markerEnd(oy0.getMarkerId(), oy0.Atq(), s, System.nanoTime(), TimeUnit.NANOSECONDS);
    }
}
