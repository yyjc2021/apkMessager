package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.3aL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class RunnableC73973aL implements Runnable {
    public static final RunnableC73973aL A00 = new RunnableC73973aL();
    public static final String __redex_internal_original_name = "PeriodThreadBoosterAppInit$disablePeriodicThreadBooster$runnable$1";

    @Override // java.lang.Runnable
    @NeverInline
    public final void run() {
        C1ZT c1zt = C1ZT.A08;
        if (c1zt == null) {
            c1zt = new C1ZT();
            C1ZT.A08 = c1zt;
        }
        c1zt.A01();
    }
}
