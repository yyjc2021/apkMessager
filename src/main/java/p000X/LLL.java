package p000X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LLL extends Fragment implements OV9 {
    public static final String __redex_internal_original_name = "AuthWebFragment";
    public MRY A00;
    public Set A01;
    public M7A A02;
    public String A03;

    @Override // p000X.OV9
    public boolean Bqr() {
        MRY mry = this.A00;
        if (mry == null || !mry.A00.canGoBack()) {
            return false;
        }
        this.A00.A00.goBack();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws IOException {
        int iA02 = C0DX.A02(1455285550);
        super.onCreate(bundle);
        this.A02 = (M7A) C95914eP.A09().A03(getActivity(), M7A.class);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A03 = bundle2.getString("WEB_FRAGMENT_LOAD_URL");
            this.A01 = AnonymousClass001.A0x();
            String[] stringArray = bundle2.getStringArray("WEB_FRAGMENT_INTERCEPT_URLS");
            if (stringArray != null) {
                for (String str : stringArray) {
                    try {
                        this.A01.add(new URI(str));
                    } catch (URISyntaxException unused) {
                    }
                }
            }
        }
        C0DX.A08(-271611429, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(846859192);
        M7A m7a = this.A02;
        OV8 ov8 = m7a.A01;
        View viewA0C = ECF.A0C(((C49852O1e) ov8).A00, viewGroup, m7a.A00);
        C24750yX.A0C(viewA0C);
        C0DX.A08(-742202134, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1110457254);
        super.onDestroyView();
        MRY mry = this.A00;
        Preconditions.checkNotNull(mry);
        WebView webView = mry.A00;
        webView.loadUrl("about:blank");
        webView.clearCache(true);
        webView.setTag(null);
        webView.clearHistory();
        webView.removeAllViews();
        webView.onPause();
        webView.destroy();
        this.A00 = null;
        C0DX.A08(1501645186, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MRY mry = new MRY();
        mry.A01 = (ProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b081a);
        WebView webView = (WebView) view.requireViewById(R.id._name_removed__res_0x7f0b0192);
        mry.A00 = webView;
        this.A00 = mry;
        webView.setFocusable(true);
        this.A00.A00.setFocusableInTouchMode(true);
        WebSettings settings = this.A00.A00.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(true);
        AbstractC44815L6u.A14(settings);
        this.A00.A00.setWebChromeClient(new LJ8(this, 2));
        this.A00.A00.setWebViewClient(new LJE(this, 6));
        if (TextUtils.isEmpty(this.A03)) {
            return;
        }
        this.A00.A00.loadUrl(this.A03);
    }
}
