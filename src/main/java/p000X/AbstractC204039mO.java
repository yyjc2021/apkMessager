package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9mO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC204039mO {
    @NeverInline
    public static final void A00(String str, boolean z) {
        int iA03 = AbstractC08010Dg.A01.A03();
        QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) C272118f.A01(16494);
        quickPerformanceLogger.markerStart(519307265, iA03);
        quickPerformanceLogger.markerAnnotate(519307265, iA03, "SURFACE_TYPE", str);
        quickPerformanceLogger.markerEnd(519307265, iA03, z ? (short) 2 : (short) 3);
    }
}
