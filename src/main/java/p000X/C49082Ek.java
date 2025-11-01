package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.2Ek */
/* loaded from: classes2.dex */
public final class C49082Ek {
    public C49072Ej A00;
    public InterfaceC880148d A01;
    public final LightweightQuickPerformanceLogger A02;

    public C49082Ek(C49072Ej c49072Ej, InterfaceC880148d interfaceC880148d, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        this.A00 = c49072Ej;
        this.A01 = interfaceC880148d;
        this.A02 = lightweightQuickPerformanceLogger;
    }

    public static C49202Ew A00(InterfaceC49092El interfaceC49092El, InterfaceC162097iB interfaceC162097iB, C49082Ek c49082Ek) {
        try {
            try {
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = c49082Ek.A02;
                if (lightweightQuickPerformanceLogger != null) {
                    lightweightQuickPerformanceLogger.markerStart(37945346);
                }
                C49202Ew c49202EwCsB = interfaceC49092El.CsB(interfaceC162097iB);
                if (lightweightQuickPerformanceLogger != null) {
                    String name = interfaceC49092El.getName();
                    if (name != null) {
                        lightweightQuickPerformanceLogger.markerAnnotate(37945346, "name", name);
                    }
                    lightweightQuickPerformanceLogger.markerEnd(37945346, c49202EwCsB.A01 != null ? (short) 2 : (short) 3);
                    lightweightQuickPerformanceLogger.markerEnd(37945346, (short) 4);
                }
                return c49202EwCsB;
            } catch (C79383mU e) {
                c49082Ek.A01.ClV(interfaceC49092El, e.getMessage(), interfaceC49092El.AYx());
                C49202Ew c49202Ew = new C49202Ew(interfaceC49092El, null);
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = c49082Ek.A02;
                if (lightweightQuickPerformanceLogger2 != null) {
                    lightweightQuickPerformanceLogger2.markerEnd(37945346, (short) 4);
                }
                return c49202Ew;
            }
        } catch (Throwable th) {
            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = c49082Ek.A02;
            if (lightweightQuickPerformanceLogger3 != null) {
                lightweightQuickPerformanceLogger3.markerEnd(37945346, (short) 4);
            }
            throw th;
        }
    }
}
