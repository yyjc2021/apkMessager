package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class D0S {
    public static C26167CVp A00(Context context, FbUserSession fbUserSession, boolean z) {
        C26167CVp c26167CVp = new C26167CVp();
        c26167CVp.A01 = fbUserSession;
        c26167CVp.A08 = z;
        c26167CVp.A03 = C273318u.A01(context, 163843);
        c26167CVp.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66213);
        c26167CVp.A05 = AbstractC22354AkF.A0F();
        c26167CVp.A07 = AbstractC22354AkF.A0L();
        c26167CVp.A06 = C273518x.A00(82200);
        c26167CVp.A02 = AbstractC22352AkD.A0D(C25682C3t.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26167CVp;
    }
}
