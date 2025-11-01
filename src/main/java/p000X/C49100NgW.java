package p000X;

import android.webkit.CookieManager;

/* renamed from: X.NgW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49100NgW implements OYL {
    public static CookieManager A00;

    @Override // p000X.OYL
    public void CoF() {
        if (A00 == null) {
            C18960nH.A0G("SystemCookieManager", "cookieManager is null");
        }
        CookieManager cookieManager = A00;
        if (cookieManager != null) {
            cookieManager.removeAllCookies(null);
        }
    }

    @Override // p000X.OYL
    public void Cxs(String str, String str2) {
        if (A00 == null) {
            C18960nH.A0G("SystemCookieManager", "cookieManager is null");
        }
        CookieManager cookieManager = A00;
        if (cookieManager != null) {
            cookieManager.setCookie(str, str2);
        }
    }

    @Override // p000X.OYL
    public void Cxt(C48158Mus c48158Mus, String str, String str2) {
        if (A00 == null) {
            C18960nH.A0G("SystemCookieManager", "cookieManager is null");
        }
        CookieManager cookieManager = A00;
        if (cookieManager != null) {
            cookieManager.setCookie(str, str2, new C48835Nbm(c48158Mus));
        }
    }

    @Override // p000X.OYL
    public void DIG() {
        A00 = CookieManager.getInstance();
    }

    @Override // p000X.OYL
    public void flush() {
        try {
            if (A00 == null) {
                C18960nH.A0G("SystemCookieManager", "cookieManager is null");
            }
            CookieManager cookieManager = A00;
            if (cookieManager != null) {
                cookieManager.flush();
            }
        } catch (Exception e) {
            C18960nH.A0J("SystemCookieManager", "error flushing cookies", e);
        }
    }
}
