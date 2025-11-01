package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* loaded from: classes9.dex */
public final class O19 implements OZX {
    public QuickPerformanceLogger A00;

    @Override // p000X.OZX
    public void BfB(String str, String str2) {
        C24750yX.A0G(str2, 1);
        this.A00.markerAnnotate(614284135, str, str2);
    }

    @Override // p000X.OZX
    public void BfZ(boolean z, String str) {
        C24750yX.A0G(str, 1);
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        quickPerformanceLogger.markerAnnotate(614284135, "end_reason", str);
        quickPerformanceLogger.markerEnd(614284135, z ? (short) 2 : (short) 3);
    }

    @Override // p000X.OZX
    public void Bga(String str) {
        this.A00.markerPoint(614284135, str);
    }
}
