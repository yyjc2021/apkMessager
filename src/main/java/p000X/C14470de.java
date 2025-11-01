package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.0de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C14470de {
    public final int A00;
    public final LightweightQuickPerformanceLogger A01;

    public final C14460dd A00(String str) {
        C24750yX.A0G(str, 0);
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A01;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerPoint(this.A00, AbstractC10760Rg.A0Z(str, "_begin"));
        }
        AbstractC14480df.A01(str);
        return new C14460dd(this, str);
    }

    public C14470de(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, int i) {
        this.A01 = lightweightQuickPerformanceLogger;
        this.A00 = i;
    }
}
