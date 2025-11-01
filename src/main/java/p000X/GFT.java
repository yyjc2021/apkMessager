package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFT {
    public static Ff1 A00(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1J(context, fbUserSession);
        Ff1 ff1 = new Ff1();
        ff1.A04 = str;
        ff1.A00 = fbUserSession;
        ff1.A01 = C273318u.A01(context, 68401);
        ff1.A02 = AbstractC22354AkF.A0U(context);
        ff1.A03 = C273518x.A00(100340);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ff1;
    }
}
