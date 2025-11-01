package p000X;

import android.net.Uri;
import android.webkit.WebView;

/* loaded from: classes9.dex */
public final class NLN {
    public static final C50612Kw A02;
    public static final String A03;
    public static final String A04;
    public final C0NH A00;
    public final C83953vD A01;

    static {
        String simpleName = NLN.class.getSimpleName();
        A03 = simpleName.concat("_disallowed_domain_load_event");
        A04 = simpleName.concat("_disallowed_scheme_load_event");
        A02 = C50612Kw.A00("http", "https");
    }

    public NLN() {
        C0NH c0nhA0D = C18O.A0D();
        this.A00 = c0nhA0D;
        this.A01 = new C83953vD(c0nhA0D, "content-SecureWebViewHelper");
    }

    public static final NLN A00() {
        return new NLN();
    }

    public void A01(WebView webView, String str) {
        C0NH c0nh;
        String str2;
        Uri uriA02 = C0C4.A02(this.A01, str);
        if (uriA02 != null) {
            String strA00 = AnonymousClass089.A00(new C0Ha().A03(uriA02, AnonymousClass089.A04));
            if (!A02.contains(uriA02.getScheme())) {
                C18960nH.A0C(NLN.class, "Disallowed scheme: %s", strA00);
                c0nh = this.A00;
                str2 = A04;
            } else if (C53A.A01(uriA02)) {
                webView.loadUrl(str);
                return;
            } else {
                C18960nH.A0C(NLN.class, "Attempt to load a non allowed url: %s", strA00);
                c0nh = this.A00;
                str2 = A03;
            }
            c0nh.DBI(str2, "url: ".concat(strA00));
        }
    }
}
