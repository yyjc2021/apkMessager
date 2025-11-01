package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9yw */
/* loaded from: classes5.dex */
public final class C210019yw {
    public static C8KY A00(Context context, FbUserSession fbUserSession, String str) {
        int iA0A = AbstractC165627oS.A0A(fbUserSession, context, 2);
        C8KY c8ky = new C8KY(str);
        c8ky.A02 = fbUserSession;
        c8ky.A01 = context;
        c8ky.A09 = AbstractC29061Hl.A00(context, fbUserSession, 66451);
        c8ky.A0I = AbstractC29061Hl.A00(context, fbUserSession, 66483);
        c8ky.A08 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        c8ky.A0G = AbstractC29061Hl.A00(context, fbUserSession, 66477);
        c8ky.A0C = AbstractC29061Hl.A00(context, fbUserSession, 66075);
        c8ky.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        c8ky.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66071);
        c8ky.A0H = AbstractC29061Hl.A00(context, fbUserSession, 68132);
        c8ky.A07 = AbstractC29061Hl.A00(context, fbUserSession, 66475);
        c8ky.A06 = AbstractC29061Hl.A02(fbUserSession, 67108);
        c8ky.A0J = C273318u.A01(context, 66519);
        c8ky.A0B = AbstractC29061Hl.A00(context, fbUserSession, 66018);
        c8ky.A0E = C18N.A0L();
        c8ky.A0K = C273318u.A00(16396);
        c8ky.A0F = C273518x.A00(83171);
        c8ky.A0D = C273318u.A00(66851);
        c8ky.A0S = new AQI(c8ky);
        c8ky.A0U = C187098rB.A00(C0RG.A01, c8ky, 9);
        c8ky.A0R = new C1917191o(c8ky, 8);
        c8ky.A0P = new C9RN(c8ky, 2);
        c8ky.A0L = new C9RE(c8ky, 5);
        c8ky.A0N = new C9RJ(c8ky, 1);
        c8ky.A0T = C187098rB.A00(C0RG.A0C, c8ky, 8);
        c8ky.A0M = new C9RG(c8ky, iA0A);
        c8ky.A0O = new C9RL(c8ky, 4);
        c8ky.A0Q = new C206119q6(c8ky);
        c8ky.A0A = AbstractC165607oQ.A0P();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c8ky;
    }
}
