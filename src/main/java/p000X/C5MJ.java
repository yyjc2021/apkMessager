package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.5MJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5MJ {
    public final C273418w A00 = C273518x.A00(16494);

    public static final int A00(String str, String str2) {
        return (str != null ? str.hashCode() : 0) + (str2 != null ? str2.hashCode() : 0);
    }

    public static final QuickPerformanceLogger A01(C5MJ c5mj) {
        return (QuickPerformanceLogger) c5mj.A00.A00.get();
    }

    public final void A02(String str, String str2) {
        A01(this).markerEnd(564401758, A00(str, str2), (short) 467);
    }

    public final void A03(String str, String str2) {
        A01(this).markerPoint(564401758, A00(str, str2), "construct_end");
    }

    public final void A04(String str, String str2) {
        A01(this).markerPoint(564401758, A00(str, str2), "construct_start");
    }

    public final void A05(String str, String str2) {
        A01(this).markerPoint(564401758, A00(str, str2), "parse_end");
    }

    public final void A06(String str, String str2) {
        A01(this).markerPoint(564401758, A00(str, str2), "parse_start");
    }

    public final void A07(String str, String str2) {
        int iA00 = A00(str, str2);
        A01(this).markerStart(564401758, iA00);
        if (str != null) {
            A01(this).markerAnnotate(564401758, iA00, "entrypoint", str);
        }
        if (str2 != null) {
            A01(this).markerAnnotate(564401758, iA00, "animation", str2);
        }
    }
}
