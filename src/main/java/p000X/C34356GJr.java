package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.GJr */
/* loaded from: classes7.dex */
public final class C34356GJr {
    public final C273418w A00 = C273318u.A00(98385);
    public final C273418w A01 = AbstractC165607oQ.A0Q();

    @NeverInline
    public static final Uri A00(C34356GJr c34356GJr, String str) {
        return ECG.A06(ECI.A0B().authority(((C3JO) C273418w.A0D(((FuJ) C273418w.A0D(c34356GJr.A00)).A00)).A00()).path(str));
    }

    public final void A01(FbUserSession fbUserSession, Context context) throws NumberFormatException {
        C24750yX.A0I(fbUserSession, context);
        C140926iV c140926iVA0K = ECH.A0K(this.A01);
        C273418w.A0G(this.A00);
        c140926iVA0K.A0M(context, A00(this, "/help/messenger-app/204908296312159"), fbUserSession, "BlockUtils.openLearnMoreLinkForBlock");
    }
}
