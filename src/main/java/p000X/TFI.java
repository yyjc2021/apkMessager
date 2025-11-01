package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* loaded from: classes11.dex */
public final class TFI {
    public final /* synthetic */ THA A00;
    public final /* synthetic */ C58560TSl A01;
    public final /* synthetic */ TMB A02;
    public final /* synthetic */ Sff A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public TFI(THA tha, C58560TSl c58560TSl, TMB tmb, Sff sff, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        this.A00 = tha;
        this.A01 = c58560TSl;
        this.A08 = z;
        this.A09 = z2;
        this.A02 = tmb;
        this.A04 = num;
        this.A07 = str;
        this.A05 = str2;
        this.A03 = sff;
        this.A06 = str3;
    }

    public void A00(Throwable th) {
        C24750yX.A0G(th, 0);
        THA tha = this.A00;
        String message = th.getMessage();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = tha.A02;
        int i = tha.A00;
        int i2 = tha.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "init_and_begin_register_network_call_error");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, message, i, i2);
        TMB.A00(null, SUR.A07, this.A02, th);
    }
}
