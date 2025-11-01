package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class OCE implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onHideBannerAdAsync$1";
    public final /* synthetic */ QuicksilverWebviewService A00;
    public final /* synthetic */ String A01;

    public OCE(QuicksilverWebviewService quicksilverWebviewService, String str) {
        this.A01 = str;
        this.A00 = quicksilverWebviewService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("promiseID", this.A01);
        this.A00.A0B(bundleA0G, MJD.A04);
    }
}
