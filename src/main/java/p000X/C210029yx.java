package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yx */
/* loaded from: classes5.dex */
public final class C210029yx {
    public static C197369Rj A00(Context context, FbUserSession fbUserSession, String str) {
        C18P.A1I(fbUserSession, context);
        C197369Rj c197369Rj = new C197369Rj(str);
        c197369Rj.A02 = fbUserSession;
        c197369Rj.A01 = context;
        c197369Rj.A0B = AbstractC165607oQ.A0J();
        c197369Rj.A08 = C273518x.A00(66506);
        c197369Rj.A07 = C273318u.A01(context, 147967);
        c197369Rj.A05 = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        c197369Rj.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        c197369Rj.A06 = AbstractC165607oQ.A0R(context, fbUserSession);
        c197369Rj.A09 = AbstractC29061Hl.A00(context, fbUserSession, 66444);
        c197369Rj.A0A = AbstractC29061Hl.A00(context, fbUserSession, 66079);
        c197369Rj.A03 = AbstractC29061Hl.A02(fbUserSession, 66850);
        c197369Rj.A0C = new C188518uc(c197369Rj, 16);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197369Rj;
    }
}
