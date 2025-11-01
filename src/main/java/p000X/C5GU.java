package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5GU, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5GU {
    public final int A00;
    public final LightweightQuickPerformanceLogger A01;

    public C5GU(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, int i) {
        C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
        this.A01 = lightweightQuickPerformanceLogger;
        this.A00 = i;
    }

    public final void A00() {
        this.A01.markerStart(this.A00);
    }

    public final void A01(String str) {
        this.A01.markerPoint(this.A00, str);
    }

    public final void A02(String str, long j) {
        this.A01.markerAnnotate(this.A00, str, j);
    }

    public final void A03(String str, String str2) {
        C24750yX.A0I(str, str2);
        this.A01.markerAnnotate(this.A00, str, str2);
    }

    @NeverInline
    public final void A04(boolean z, String str) {
        if (str != null) {
            this.A01.markerAnnotate(this.A00, "failure_reason", str);
        }
        this.A01.markerEnd(this.A00, z ? (short) 2 : (short) 3);
    }
}
