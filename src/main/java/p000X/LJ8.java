package p000X;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ProgressBar;
import com.facebook.nativetemplates.p080fb.action.zeroopenzeroratedcheckoutv2.OpenZeroRatedCheckoutActivity;
import com.facebook.secure.securewebview.SecureWebView;
import com.google.common.base.Preconditions;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class LJ8 extends WebChromeClient {

    /* renamed from: $t */
    public final int f2712$t;
    public final Object A00;

    public LJ8(Object obj, int i) {
        this.f2712$t = i;
        this.A00 = obj;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i) throws JSONException {
        String str;
        ProgressBar progressBar;
        switch (this.f2712$t) {
            case 0:
                OpenZeroRatedCheckoutActivity openZeroRatedCheckoutActivity = (OpenZeroRatedCheckoutActivity) this.A00;
                ProgressBar progressBar2 = openZeroRatedCheckoutActivity.A04;
                str = "progressBar";
                if (progressBar2 != null) {
                    progressBar2.setProgress(i);
                    SecureWebView secureWebView = openZeroRatedCheckoutActivity.A0A;
                    if (secureWebView == null) {
                        str = "webView";
                        break;
                    } else {
                        String url = secureWebView.getUrl();
                        String str2 = openZeroRatedCheckoutActivity.A0D;
                        if (str2 == null || !str2.equals(url) || i < openZeroRatedCheckoutActivity.A01) {
                            OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0G, openZeroRatedCheckoutActivity, url, null);
                            openZeroRatedCheckoutActivity.A0D = url;
                            openZeroRatedCheckoutActivity.A01 = i;
                        }
                        if (i != 100) {
                            return;
                        }
                        OpenZeroRatedCheckoutActivity.A1A(EnumC46667MKt.A0F, openZeroRatedCheckoutActivity, url, null);
                        ProgressBar progressBar3 = openZeroRatedCheckoutActivity.A04;
                        if (progressBar3 != null) {
                            progressBar3.setProgress(0);
                            return;
                        }
                    }
                }
                break;
            case 1:
                C24750yX.A0G(webView, 0);
                super.onProgressChanged(webView, i);
                progressBar = ((LLG) this.A00).A01;
                if (progressBar == null) {
                    str = "progressBar";
                    break;
                }
                progressBar.setProgress(i);
                return;
            default:
                super.onProgressChanged(webView, i);
                MRY mry = ((LLL) this.A00).A00;
                Preconditions.checkNotNull(mry);
                progressBar = mry.A01;
                progressBar.setProgress(i);
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
