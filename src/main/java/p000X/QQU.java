package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* loaded from: classes10.dex */
public final class QQU {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public final void A00(int i, String str) {
        C0M4 c0m4 = this.A00.A00;
        C18N.A0W(c0m4).markerAnnotate(970525681, i, ECE.A00(11), str);
        C18N.A0W(c0m4).markerEnd(970525681, i, (short) 3);
    }

    public final void A01(String str, int i) {
        C273418w.A0C(this.A00).markerPoint(970525681, i, str);
    }

    public final void A02(String str, int i, boolean z) {
        C0M4 c0m4 = this.A00.A00;
        ((LightweightQuickPerformanceLogger) c0m4.get()).markerStartWithCancelPolicy(970525681, false, i);
        C18N.A0W(c0m4).markerAnnotate(970525681, i, "originator", "CameraRollInspirationStorageAppScoped");
        C18N.A0W(c0m4).markerAnnotate(970525681, i, "method", str);
        C18N.A0W(c0m4).markerAnnotate(970525681, i, AbstractC22351AkC.A00(159), z);
    }
}
