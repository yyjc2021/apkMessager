package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Cw0 */
/* loaded from: classes6.dex */
public final class C27491Cw0 {
    public final C273418w A00 = C273518x.A00(100027);
    public final C273418w A01 = C273518x.A00(16469);

    public final void A00(Context context, FbUserSession fbUserSession, String str) throws NumberFormatException {
        C24750yX.A0G(fbUserSession, 0);
        if (str == null) {
            str = "https://transparency.meta.com/policies/community-standards/";
        }
        Uri uriA0A = AbstractC22356AkH.A0A(AbstractC93734aB.A0H(str).buildUpon(), "locale", ((C1D3) C273418w.A0D(this.A01)).A01());
        C140926iV c140926iV = (C140926iV) C273418w.A0D(this.A00);
        C24750yX.A0F(uriA0A);
        c140926iV.A0M(context, uriA0A, fbUserSession, "CommunityStandardsLauncher.launchPolicyPage");
    }
}
