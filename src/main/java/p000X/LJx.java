package p000X;

import com.facebook.secure.securewebview.SecureWebView;

/* loaded from: classes9.dex */
public final class LJx extends C0RY {
    public SecureWebView A00;

    public LJx() {
        super(false);
    }

    @Override // p000X.C0RY
    public void A02() {
        boolean zCanGoBack;
        SecureWebView secureWebView = this.A00;
        if (secureWebView == null || !secureWebView.canGoBack()) {
            zCanGoBack = false;
        } else {
            this.A00.goBack();
            zCanGoBack = this.A00.canGoBack();
        }
        A04(zCanGoBack);
    }
}
