package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* loaded from: classes9.dex */
public final class OFY implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onLoadBannerAdAsync$1";
    public final /* synthetic */ LID A00;
    public final /* synthetic */ QuicksilverWebviewService A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public OFY(LID lid, QuicksilverWebviewService quicksilverWebviewService, String str, String str2, String str3) {
        this.A04 = str;
        this.A03 = str2;
        this.A02 = str3;
        this.A00 = lid;
        this.A01 = quicksilverWebviewService;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("promiseID", this.A04);
        bundleA0G.putString("placementID", this.A03);
        bundleA0G.putString("bannerPosition", this.A02);
        LID lid = this.A00;
        String str = lid.A0K.A0K;
        if (str == null) {
            str = "";
        }
        bundleA0G.putString("sessionID", str);
        bundleA0G.putString("playerID", lid.A0L.A0L);
        this.A01.A0B(bundleA0G, MJD.A0O);
    }
}
