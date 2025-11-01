package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yu */
/* loaded from: classes5.dex */
public final class C209999yu {
    public static C197309Rd A00(Context context, FbUserSession fbUserSession, String str) {
        C24750yX.A0J(fbUserSession, context);
        C197309Rd c197309Rd = new C197309Rd(str);
        c197309Rd.A01 = fbUserSession;
        c197309Rd.A00 = context;
        c197309Rd.A02 = C273518x.A00(114922);
        c197309Rd.A03 = AbstractC165607oQ.A0N();
        c197309Rd.A05 = new C190528y9(c197309Rd, 9);
        c197309Rd.A07 = C91U.A00();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c197309Rd;
    }
}
