package p000X;

/* loaded from: classes7.dex */
public final class HB4 implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowSectionsLoader$loadMore$1";
    public final /* synthetic */ C32830Fcx A00;

    public HB4(C32830Fcx c32830Fcx) {
        this.A00 = c32830Fcx;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FTD ftd;
        C32830Fcx c32830Fcx = this.A00;
        if (c32830Fcx.A0A != null) {
            C273418w.A0G(c32830Fcx.A04);
            if (!C34267GFq.A00(c32830Fcx.A01) || (ftd = c32830Fcx.A0A) == null) {
                return;
            }
            ftd.A00.A00.DCO();
        }
    }
}
