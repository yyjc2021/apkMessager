package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;

/* renamed from: X.TEi, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58417TEi {
    public final /* synthetic */ THA A00;
    public final /* synthetic */ TMB A01;

    public C58417TEi(THA tha, TMB tmb) {
        this.A00 = tha;
        this.A01 = tmb;
    }

    public void A00(Throwable th) {
        C24750yX.A0G(th, 0);
        THA tha = this.A00;
        String message = th.getMessage();
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = tha.A02;
        int i = tha.A00;
        int i2 = tha.A01;
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "finish_register_network_end");
        lightweightQuickPerformanceLogger.markerPoint(i, i2, "finish_register_network_call_error");
        AbstractC56224RyX.A1D(lightweightQuickPerformanceLogger, message, i, i2);
        TMB.A00(null, SUR.A07, this.A01, th);
    }
}
