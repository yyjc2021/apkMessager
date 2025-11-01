package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFk {
    public static EFS A00(Context context, FbUserSession fbUserSession, C2B8 c2b8) {
        C18P.A1I(context, fbUserSession);
        EFS efs = new EFS();
        efs.A00 = context;
        efs.A01 = fbUserSession;
        efs.A06 = c2b8;
        efs.A04 = C273518x.A00(16755);
        efs.A03 = AbstractC29061Hl.A00(context, fbUserSession, 99125);
        efs.A02 = C273318u.A01(context, 99197);
        if (c2b8 == C2B8.A0S) {
            efs.A07 = ((C5TV) C1C7.A02(context, fbUserSession, 49281)).A0G.A02;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return efs;
    }
}
