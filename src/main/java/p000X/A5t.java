package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public abstract class A5t {
    public static final QuickPerformanceLogger A00;
    public static final boolean A01;

    static {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance == null) {
            throw AnonymousClass001.A0P("QPL instance not initialized");
        }
        A00 = qPLInstance;
        A01 = C18N.A1X(AbstractC93744aC.A0L(AbstractC93734aB.A0b()), 36317036569636856L);
    }

    @NeverInline
    public static final void A00(String str) {
        QuickPerformanceLogger quickPerformanceLogger = A00;
        if (quickPerformanceLogger.isMarkerOn(454302975) && A01) {
            quickPerformanceLogger.markerPoint(454302975, str);
        }
    }

    @NeverInline
    public static final void A01(String str, String str2) {
        C24750yX.A0G(str2, 1);
        QuickPerformanceLogger quickPerformanceLogger = A00;
        if (quickPerformanceLogger.isMarkerOn(454302975) && A01) {
            quickPerformanceLogger.markerAnnotate(454302975, str, str2);
        }
    }

    public static final void A02(String str, Throwable th, String str2) {
        if (A01) {
            QuickPerformanceLogger quickPerformanceLogger = A00;
            quickPerformanceLogger.markerStart(454308421);
            String message = th.getMessage();
            if (message == null) {
                message = ECE.A00(46);
            }
            quickPerformanceLogger.markerAnnotate(454308421, "error_details", AbstractC10760Rg.A13("Tag: ", str, ", Message: ", str2, ", Cause: ", message));
            quickPerformanceLogger.markerEnd(454308421, (short) 2);
        }
    }

    public static final void A03(short s) {
        QuickPerformanceLogger quickPerformanceLogger = A00;
        if (quickPerformanceLogger.isMarkerOn(454302975) && A01) {
            quickPerformanceLogger.markerEnd(454302975, s);
        }
    }
}
