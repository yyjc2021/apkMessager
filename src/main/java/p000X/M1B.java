package p000X;

import android.graphics.Bitmap;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.facebook.privacyflowtrigger.messenger.MessengerPrivacyFlowActivity;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class M1B extends C21370rX implements InterfaceC21420rc {
    public final /* synthetic */ MessengerPrivacyFlowActivity A00;

    public M1B(MessengerPrivacyFlowActivity messengerPrivacyFlowActivity) {
        this.A00 = messengerPrivacyFlowActivity;
    }

    @Override // p000X.C21370rX
    public void A05(WebView webView, String str) {
        C24750yX.A0I(webView, str);
        ProgressBar progressBar = this.A00.A00;
        if (progressBar == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        progressBar.setVisibility(8);
        super.A05(webView, str);
    }

    @Override // p000X.C21370rX
    public void A06(WebView webView, String str, Bitmap bitmap) {
        boolean zA0U = C24750yX.A0U(webView, str);
        ProgressBar progressBar = this.A00.A00;
        if (progressBar == null) {
            C24750yX.A0O("loadingIndicator");
            throw C0RU.createAndThrow();
        }
        progressBar.setVisibility(zA0U ? 1 : 0);
        super.A06(webView, str, bitmap);
    }

    @Override // p000X.InterfaceC21420rc
    public boolean AP7(WebView webView, String str) {
        C24750yX.A0G(str, 1);
        if (!AbstractC18130li.A0V(str, "__m_async_page__", false)) {
            return false;
        }
        List listA0w = C18O.A0w(str, "&", 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA0w) {
            if (!C24750yX.areEqual(obj, "__m_async_page__")) {
                arrayListA0t.add(obj);
            }
        }
        webView.loadUrl(C18O.A0j("&", arrayListA0t, null));
        return true;
    }
}
