package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4aI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C93804aI {
    public final C273418w A00 = C273518x.A00(16494);
    public final int A01;

    public C93804aI(int i) {
        this.A01 = i;
    }

    public final void A00() {
        C273418w.A0C(this.A00).markerStart(this.A01);
    }

    @NeverInline
    public final void A01(String str) {
        ((QuickPerformanceLogger) this.A00.A00.get()).markerPoint(this.A01, str);
    }

    @NeverInline
    public final void A02(String str, int i) {
        ((QuickPerformanceLogger) this.A00.A00.get()).markerAnnotate(this.A01, str, i);
    }

    public final void A03(String str, String str2) {
        C24750yX.A0G(str2, 2);
        ((QuickPerformanceLogger) this.A00.A00.get()).markerAnnotate(this.A01, str, str2);
    }

    public final void A04(boolean z) {
        C273418w.A0C(this.A00).markerEnd(this.A01, z ? (short) 2 : (short) 3);
    }
}
