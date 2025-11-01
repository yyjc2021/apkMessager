package p000X;

import com.google.android.gms.internal.gtm.zzcj;

/* renamed from: X.TvM */
/* loaded from: classes11.dex */
public final class RunnableC59679TvM implements Runnable {
    public static final String __redex_internal_original_name = "zzak";
    public final /* synthetic */ C56675SRe A00;
    public final /* synthetic */ U76 A01;

    public RunnableC59679TvM(C56675SRe c56675SRe, U76 u76) {
        this.A00 = c56675SRe;
        this.A01 = u76;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C56685SRo c56685SRo = this.A00.A00;
        U76 u76 = this.A01;
        long j = c56685SRo.A00;
        C58400TDc.A00();
        c56685SRo.A0N();
        C56678SRh c56678SRh = ((TVA) c56685SRo).A00.A0D;
        TRs.A01(c56678SRh);
        long jA0P = c56678SRh.A0P();
        c56685SRo.A0I("Dispatching local hits. Elapsed time since last dispatch (ms)", Long.valueOf(jA0P != 0 ? Math.abs(System.currentTimeMillis() - jA0P) : -1L));
        C56685SRo.A04(c56685SRo);
        try {
            C56685SRo.A05(c56685SRo);
            AbstractC56687SRq.A08(c56685SRo);
            if (u76 != null) {
                C59377TnH c59377TnH = (C59377TnH) u76;
                c59377TnH.A00.A01.post(c59377TnH.A01);
            }
            if (c56685SRo.A00 != j) {
                zzcj.A00(c56685SRo);
            }
        } catch (Exception e) {
            c56685SRo.A0K("Local dispatch failed", e);
            AbstractC56687SRq.A08(c56685SRo);
            if (u76 != null) {
                C59377TnH c59377TnH2 = (C59377TnH) u76;
                c59377TnH2.A00.A01.post(c59377TnH2.A01);
            }
        }
    }
}
