package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.GRw */
/* loaded from: classes7.dex */
public final class C34437GRw {
    public final C273418w A00 = AbstractC165607oQ.A0P();
    public final C273418w A01 = AbstractC165607oQ.A0L();

    public static final QuickPerformanceLogger A00(C34437GRw c34437GRw) {
        return C273418w.A0C(c34437GRw.A01);
    }

    public static void A01(C34437GRw c34437GRw) {
        ((C0Js) c34437GRw.A00.A00.get()).now();
    }

    public static final void A02(C34437GRw c34437GRw) {
        A01(c34437GRw);
    }

    public static final void A03(C34437GRw c34437GRw, String str) {
        C273418w.A0C(c34437GRw.A01).markerStart(628368671, false);
        C273418w.A0C(c34437GRw.A01).markerAnnotate(628368671, "logger_version", 0);
        C273418w.A0C(c34437GRw.A01).markerAnnotate(628368671, "sync_type", str);
        A01(c34437GRw);
    }
}
