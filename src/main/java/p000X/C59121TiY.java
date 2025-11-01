package p000X;

import com.facebook.ohai.ohaiconfigprovider.base.OHAIConfig;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.TiY */
/* loaded from: classes11.dex */
public final class C59121TiY implements InterfaceC50509OWa {
    public final /* synthetic */ int A00;
    public final /* synthetic */ S0M A01;
    public final /* synthetic */ C4Z9 A02;
    public final /* synthetic */ C56311S0e A03;
    public final /* synthetic */ String A04;

    public C59121TiY(S0M s0m, C4Z9 c4z9, C56311S0e c56311S0e, String str, int i) {
        this.A01 = s0m;
        this.A00 = i;
        this.A04 = str;
        this.A02 = c4z9;
        this.A03 = c56311S0e;
    }

    @Override // p000X.InterfaceC50509OWa
    public void CXu(OHAIConfig oHAIConfig, boolean z) {
        S0M s0m = this.A01;
        QuickPerformanceLogger quickPerformanceLogger = s0m.A01;
        if (quickPerformanceLogger != null) {
            int i = this.A00;
            quickPerformanceLogger.markerAnnotate(689052827, i, "ohai_config_fetched_from", z ? "network" : "disk");
            quickPerformanceLogger.markerPoint(689052827, i, "ohai_config_fetched");
        }
        synchronized (s0m.A02) {
            s0m.A00 = oHAIConfig;
        }
        S0M.A00(s0m, this.A02, oHAIConfig, quickPerformanceLogger, this.A03, this.A04, this.A00);
    }

    @Override // p000X.InterfaceC50509OWa
    public void onFailure(Throwable th) {
        QuickPerformanceLogger quickPerformanceLogger = this.A01.A01;
        if (quickPerformanceLogger != null) {
            int i = this.A00;
            quickPerformanceLogger.markerPoint(689052827, i, "ohai_config_fetch_failed");
            quickPerformanceLogger.markerEnd(689052827, i, (short) 3);
        }
        C56311S0e c56311S0e = this.A03;
        if (c56311S0e != null) {
            C139866gc c139866gc = c56311S0e.A02;
            C139866gc.A01(c139866gc).markerPoint(973799425, C139866gc.A00(c139866gc, c56311S0e.A01), "ohai_config_fetch_error");
        }
        C4Z9 c4z9 = this.A02;
        String message = th.getMessage();
        if (message == null) {
            message = "OHAI config fetch failed";
        }
        c4z9.C4b(message);
    }
}
