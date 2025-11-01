package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.8Bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174278Bu {
    public final QuickPerformanceLogger A00;
    public final C174288Bv A01;
    public final C0K4 A02;

    public C174278Bu(QuickPerformanceLogger quickPerformanceLogger) {
        C24750yX.A0G(quickPerformanceLogger, 1);
        this.A00 = quickPerformanceLogger;
        this.A02 = AnonymousClass016.A00(C0RG.A0C, new C186638qM(this, 30));
        this.A01 = new C174288Bv(this);
    }

    public static QuickPerformanceLogger A00(C273418w c273418w) {
        return ((C174278Bu) c273418w.A00.get()).A00;
    }

    @NeverInline
    public final C176488Lz A01() {
        return (C176488Lz) this.A02.getValue();
    }

    public final void A02(String str, boolean z, boolean z2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        quickPerformanceLogger.markerStart(887568194);
        quickPerformanceLogger.markerPoint(887568194, "button_tapped");
        quickPerformanceLogger.markerAnnotate(887568194, "entrypoint", str);
        quickPerformanceLogger.markerAnnotate(887568194, "enable_video", z);
        quickPerformanceLogger.markerAnnotate(887568194, "is_video_call", z2);
    }

    @NeverInline
    public final void A03(String str, boolean z, boolean z2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        quickPerformanceLogger.markerStart(887560851, false);
        if (str != null) {
            quickPerformanceLogger.markerPoint(887560851, "button_tapped");
            quickPerformanceLogger.markerAnnotate(887560851, "entrypoint", str);
            quickPerformanceLogger.markerAnnotate(887560851, "remote_ended", false);
        }
        quickPerformanceLogger.markerAnnotate(887560851, "connected", z);
        quickPerformanceLogger.markerAnnotate(887560851, "is_video_call", z2);
    }

    public final void A04(String str, boolean z, boolean z2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        quickPerformanceLogger.markerStart(887558797);
        quickPerformanceLogger.markerPoint(887558797, "button_tapped");
        quickPerformanceLogger.markerAnnotate(887558797, "entrypoint", str);
        quickPerformanceLogger.markerAnnotate(887558797, "enable_audio", z);
        quickPerformanceLogger.markerAnnotate(887558797, "is_video_call", z2);
    }
}
