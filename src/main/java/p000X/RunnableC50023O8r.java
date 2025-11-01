package p000X;

import android.view.View;
import com.facebook.quicksilver.webviewprocess.QuicksilverWebViewActivity;

/* renamed from: X.O8r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50023O8r implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverWebViewActivity$onHideBanner$1";
    public final /* synthetic */ QuicksilverWebViewActivity A00;

    public RunnableC50023O8r(QuicksilverWebViewActivity quicksilverWebViewActivity) {
        this.A00 = quicksilverWebViewActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC50525OWv interfaceC50525OWv;
        QuicksilverWebViewActivity quicksilverWebViewActivity = this.A00;
        View view = quicksilverWebViewActivity.A01;
        if (view == null || (interfaceC50525OWv = quicksilverWebViewActivity.A03) == null) {
            return;
        }
        interfaceC50525OWv.destroyBannerAd(view);
        quicksilverWebViewActivity.A01 = null;
    }
}
