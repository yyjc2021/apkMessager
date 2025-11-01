package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.FdE */
/* loaded from: classes7.dex */
public final class C32846FdE {
    public C0M4 A00;

    public void A00(Context context, FbUserSession fbUserSession, String str) throws NumberFormatException {
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                ((C140926iV) this.A00.get()).A0M(context, uriA04, fbUserSession, "MarketplaceUniversalNavigationUtil.openMarketplaceDeeplink");
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }
}
