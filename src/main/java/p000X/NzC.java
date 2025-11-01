package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class NzC implements InterfaceC44330Kuq {
    public final /* synthetic */ QuicksilverWebviewService A00;

    public NzC(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.InterfaceC44330Kuq
    public final void BwW() {
        QuicksilverWebviewService quicksilverWebviewService = this.A00;
        if (((C40340JAj) C273418w.A0D(quicksilverWebviewService.A0t)).A02 == null && C18N.A1X(new C27190CqL(C18P.A0K()).A01, 72343166413973127L)) {
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("showtournamenticon", true);
        quicksilverWebviewService.A0B(bundleA0G, MJD.A0S);
    }
}
