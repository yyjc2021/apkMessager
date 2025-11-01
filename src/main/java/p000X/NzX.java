package p000X;

import android.content.Context;
import android.webkit.CookieManager;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.securewebview.SecureWebView;

/* loaded from: classes9.dex */
public final class NzX implements InterfaceC90334Jk {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C25257BtD A01;

    public NzX(FbUserSession fbUserSession, C25257BtD c25257BtD) {
        this.A00 = fbUserSession;
        this.A01 = c25257BtD;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        SecureWebView secureWebView;
        C24750yX.A0G(context, 0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        Nzw nzw = new Nzw(context, 2);
        C21210rH c21210rH = new C21210rH();
        C14000cq c14000cq = new C14000cq();
        c14000cq.A05("https");
        c14000cq.A02("messenger.com");
        AbstractC18500mL abstractC18500mLA00 = c14000cq.A00();
        C24750yX.A0C(abstractC18500mLA00);
        c21210rH.A00.add(abstractC18500mLA00);
        InterfaceC15950gF[] interfaceC15950gFArr = {nzw};
        for (char c = 0; c < 1; c = 1) {
            c21210rH.A01.add(interfaceC15950gFArr[c]);
        }
        C21180rE c21180rEA01 = c21210rH.A01();
        try {
            secureWebView = new SecureWebView(context);
        } catch (RuntimeException e) {
            C18960nH.A0Q("GenericXmaYoutubePlayerWebviewPrimitiveComponent", e, "failed to init youtube webview");
            secureWebView = null;
        }
        if (secureWebView != null) {
            secureWebView.setLayoutParams(layoutParams);
            secureWebView.getSettings().setJavaScriptEnabled(true);
            secureWebView.A01 = c21180rEA01;
            secureWebView.A06.A02 = true;
            secureWebView.A05(new C21480rj());
            secureWebView.A06(new C21370rX());
            secureWebView.getSettings().setMediaPlaybackRequiresUserGesture(false);
            secureWebView.setOverScrollMode(2);
            try {
                CookieManager cookieManager = CookieManager.getInstance();
                if (cookieManager != null) {
                    cookieManager.setAcceptThirdPartyCookies(secureWebView, true);
                }
            } catch (Exception e2) {
                C18960nH.A0Q("GenericXmaYoutubePlayerWebviewPrimitiveComponent", e2, "failed to enable youtube webview cookies");
            }
            secureWebView.getSettings().setCacheMode(C18N.A1X(C1CO.A08(), 36319815413153467L) ? 2 : -1);
        }
        if (secureWebView != null) {
            return secureWebView;
        }
        TextView textView = new TextView(context);
        C25257BtD c25257BtD = this.A01;
        textView.setText(2132035676);
        textView.setTextColor(c25257BtD.A02.BOd());
        textView.setGravity(17);
        return textView;
    }
}
