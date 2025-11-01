package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.8qp */
/* loaded from: classes5.dex */
public abstract class AbstractC186918qp {
    public final QuickPerformanceLogger A00;
    public final String A01;

    public AbstractC186918qp(QuickPerformanceLogger quickPerformanceLogger, String str) {
        C24750yX.A0G(quickPerformanceLogger, 1);
        this.A00 = quickPerformanceLogger;
        this.A01 = str;
    }

    public static QuickPerformanceLogger A00(C273418w c273418w) {
        return ((AbstractC186918qp) c273418w.A00.get()).A00;
    }

    public static void A01(C273418w c273418w) {
        ((AbstractC186918qp) c273418w.A00.get()).A00.markerEnd(5505089, (short) 4);
    }

    public static final void A02(AbstractC186918qp abstractC186918qp, int i) {
        QuickPerformanceLogger quickPerformanceLogger = abstractC186918qp.A00;
        quickPerformanceLogger.markerStart(i);
        quickPerformanceLogger.markerTag(i, AbstractC10760Rg.A0Z("product_name:", abstractC186918qp.A01));
    }

    public final void A03(boolean z, boolean z2) {
        QuickPerformanceLogger quickPerformanceLogger = this.A00;
        quickPerformanceLogger.markerStart(5505156);
        quickPerformanceLogger.markerTag(5505156, z ? "cold" : "warm");
        quickPerformanceLogger.markerTag(5505156, z2 ? "inbox" : "composer");
    }
}
