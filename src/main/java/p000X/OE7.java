package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewcommon.api.WebViewToServiceMessageEnum;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;

/* loaded from: classes9.dex */
public final class OE7 implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebViewActivity$onShowGenericActionToast$1";
    public final /* synthetic */ QuicksilverWebViewActivity A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public OE7(QuicksilverWebViewActivity quicksilverWebViewActivity, String str, String str2) {
        this.A00 = quicksilverWebViewActivity;
        this.A02 = str;
        this.A01 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QuicksilverWebViewActivity quicksilverWebViewActivity = this.A00;
        if (quicksilverWebViewActivity.A06 != null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("genericActionType", this.A02);
            bundleA0G.putString("app_id", this.A01);
            NzB nzB = quicksilverWebViewActivity.A06;
            if (nzB != null) {
                nzB.A09(bundleA0G, WebViewToServiceMessageEnum.A0J);
            }
        }
    }
}
