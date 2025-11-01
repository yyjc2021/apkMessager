package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.LUu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45176LUu extends NH4 implements InterfaceC50584Ob0, InterfaceC50582Oay, InterfaceC50581Oax {
    public FbUserSession A00;

    @Override // p000X.NH4, p000X.InterfaceC50582Oay
    public boolean shouldInterceptShouldOverrideUrlLoading(LVK lvk, String str, Boolean bool, Boolean bool2) {
        boolean zA0Q = C24750yX.A0Q(0, lvk, str);
        Uri uriA04 = C0C4.A04(str);
        if (uriA04 == null || !AbstractC17990lQ.A00(uriA04) || !"extbrowser".equals(uriA04.getAuthority()) || uriA04.getQueryParameter("url") == null) {
            return false;
        }
        String queryParameter = uriA04.getQueryParameter("url");
        C24750yX.A0F(queryParameter);
        new C14530dk().Bd4(lvk.A03(), AbstractC93734aB.A0F(queryParameter));
        return zA0Q;
    }
}
