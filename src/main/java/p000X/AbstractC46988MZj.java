package p000X;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

/* renamed from: X.MZj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC46988MZj {
    public boolean A05(LVK lvk, String str) {
        if (this instanceof LVI) {
            LVI lvi = (LVI) this;
            NBY.A00(LLK.__redex_internal_original_name, "shouldOverrideUrlLoading %s", str);
            try {
            } catch (NullPointerException e) {
                NBY.A01.A02(LLK.__redex_internal_original_name, "shouldOverrideUrlLoading error", e, new Object[0]);
            }
            if ("intent".equalsIgnoreCase(C0C4.A02(LVI.A0S, str).getScheme())) {
                NBY.A00(LLK.__redex_internal_original_name, "Using default BrowserLiteWebView URL handling for intent navigation for %s", str);
            } else {
                boolean zA04 = LVI.A04(lvi, lvk, null, null, str);
                if (zA04) {
                    return zA04;
                }
                lvi.A0I = str;
                if (lvi.A0H != null) {
                    return zA04;
                }
                lvi.A0H = str;
            }
        }
        return false;
    }

    public WebResourceResponse A06(WebResourceRequest webResourceRequest, LVK lvk) {
        C24750yX.A0G(lvk, 0);
        String strA03 = C24750yX.A03(webResourceRequest.getUrl());
        if (!(this instanceof LVI)) {
            return null;
        }
        LVI lvi = (LVI) this;
        WebResourceResponse webResourceResponseA00 = LVI.A00(C0C4.A04(strA03), lvi, "");
        return webResourceResponseA00 == null ? LVI.A01(null, lvi, lvk, strA03) : webResourceResponseA00;
    }

    public C48011Ms3 A07(String str) {
        return new C48011Ms3(null, null, null);
    }

    public void A08(LVK lvk, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C24750yX.A0G(lvk, 0);
        if (webResourceRequest.isForMainFrame()) {
            webResourceError.getErrorCode();
            webResourceError.getDescription().toString();
            C24750yX.A0C(AbstractC44811L6q.A0V(webResourceRequest));
        }
    }

    public void A09(LVK lvk, String str) {
    }
}
