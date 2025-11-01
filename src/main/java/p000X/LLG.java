package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class LLG extends Fragment {
    public static final String __redex_internal_original_name = "WebViewFragment";
    public WebView A00;
    public ProgressBar A01;
    public String A02;
    public String A03;
    public final HashSet A04 = AnonymousClass001.A0x();

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(-199607994);
        super.onCreate(bundle);
        String string = requireArguments().getString("WEB_VIEW_URL");
        if (string != null) {
            this.A02 = string;
            this.A03 = requireArguments().getString("WEB_VIEW_POST_DATA");
            requireArguments().getBoolean("WEB_VIEW_FULL_SCREEN");
            String[] stringArray = requireArguments().getStringArray("WEB_VIEW_ALLOWED_INTERCEPT_URLS");
            if (stringArray != null) {
                for (String str : stringArray) {
                    try {
                        this.A04.add(new URI(str));
                    } catch (URISyntaxException unused) {
                    }
                }
                C0DX.A08(-1524415750, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1714515283;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1039439227;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        C0DX.A02(1351919041);
        C24750yX.A0G(layoutInflater, 0);
        Context contextRequireContext = requireContext();
        C95914eP.A04();
        layoutInflater.cloneInContext(new ContextThemeWrapper(contextRequireContext, C01942._name_removed__res_0x7f1f0146));
        C95914eP.A0E();
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2142151378);
        super.onDestroyView();
        WebView webView = this.A00;
        if (webView != null) {
            webView.loadUrl("about:blank");
            WebView webView2 = this.A00;
            if (webView2 != null) {
                webView2.clearCache(true);
                CookieManager.getInstance().removeAllCookie();
                WebView webView3 = this.A00;
                if (webView3 != null) {
                    webView3.setTag(null);
                    WebView webView4 = this.A00;
                    if (webView4 != null) {
                        webView4.clearHistory();
                        WebView webView5 = this.A00;
                        if (webView5 != null) {
                            webView5.removeAllViews();
                            WebView webView6 = this.A00;
                            if (webView6 != null) {
                                webView6.onPause();
                                WebView webView7 = this.A00;
                                if (webView7 != null) {
                                    webView7.destroy();
                                    C0DX.A08(85637932, iA02);
                                    return;
                                }
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O("webView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Exception {
        String str;
        ImmutableList immutableListA00;
        C24750yX.A0G(view, 0);
        this.A00 = (WebView) view.requireViewById(R.id._name_removed__res_0x7f0b0192);
        ProgressBar progressBar = (ProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b081a);
        this.A01 = progressBar;
        if (progressBar != null) {
            progressBar.setVisibility(8);
            WebView webView = this.A00;
            if (webView != null) {
                webView.setFocusable(true);
                WebView webView2 = this.A00;
                if (webView2 != null) {
                    webView2.setFocusableInTouchMode(true);
                    WebView webView3 = this.A00;
                    if (webView3 != null) {
                        WebSettings settings = webView3.getSettings();
                        C24750yX.A0C(settings);
                        settings.setJavaScriptEnabled(true);
                        settings.setJavaScriptCanOpenWindowsAutomatically(true);
                        settings.setSupportMultipleWindows(true);
                        AbstractC44815L6u.A14(settings);
                        LJE lje = new LJE(this, 5);
                        WebView webView4 = this.A00;
                        if (webView4 != null) {
                            webView4.setWebViewClient(lje);
                            WebView webView5 = this.A00;
                            if (webView5 != null) {
                                webView5.setWebChromeClient(new LJ8(this, 1));
                                C95914eP c95914ePA0C = C95914eP.A0C();
                                C95914eP.A0F(c95914ePA0C);
                                C06D.A03(c95914ePA0C.A00.A0I, "WebViewHelper Factory is not provided!");
                                C46889MUv c46889MUv = (C46889MUv) c95914ePA0C.A00.A0I.get();
                                String str2 = AbstractC44813L6s.A0C(c46889MUv.A02).mSessionCookiesString;
                                if (str2 != null && (immutableListA00 = ((C43Z) C273418w.A0D(c46889MUv.A04)).A00(str2)) != null) {
                                    AbstractC871243m.A00(c46889MUv.A00, AbstractC22351AkC.A00(64), immutableListA00, AbstractC93754aD.A0z(c46889MUv.A05), 0);
                                    ((AnonymousClass497) C273418w.A0D(c46889MUv.A03)).Cs5();
                                }
                                String str3 = this.A03;
                                str = "loadUrl";
                                WebView webView6 = this.A00;
                                if (str3 != null) {
                                    if (webView6 != null) {
                                        String str4 = this.A02;
                                        if (str4 != null) {
                                            webView6.postUrl(str4, AbstractC44812L6r.A1Z(str3));
                                            return;
                                        }
                                    }
                                } else if (webView6 != null) {
                                    String str5 = this.A02;
                                    if (str5 != null) {
                                        webView6.loadUrl(str5);
                                        return;
                                    }
                                }
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                }
            }
            C24750yX.A0O("webView");
            throw C0RU.createAndThrow();
        }
        str = "progressBar";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
