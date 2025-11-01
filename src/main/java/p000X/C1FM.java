package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.1FM */
/* loaded from: classes2.dex */
public final class C1FM {
    public boolean A00;
    public final C273418w A02 = C273518x.A00(131128);
    public final C273418w A01 = C273518x.A00(66013);

    public static final LightweightQuickPerformanceLogger A00(C1FM c1fm) {
        return (LightweightQuickPerformanceLogger) c1fm.A02.A00.get();
    }

    public final void A01(String str) {
        if (this.A00) {
            A00(this).markerPoint(30474250, str);
            ((InterfaceC16420iF) this.A01.A00.get()).markerPoint(AbstractC10760Rg.A0Z("Strings/", str));
        }
    }
}
