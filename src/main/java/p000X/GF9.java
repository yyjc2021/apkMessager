package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GF9 {
    public static F1S A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, HN0 hn0, EnumC143056mU enumC143056mU) {
        C18P.A1I(fbUserSession, c0x0);
        C24750yX.A0G(context, 6);
        F1S f1s = new F1S();
        f1s.A03 = fbUserSession;
        f1s.A02 = c0x0;
        f1s.A0A = hn0;
        f1s.A0B = enumC143056mU;
        f1s.A00 = context;
        f1s.A01 = context;
        f1s.A08 = ECG.A0P(context);
        f1s.A05 = C273318u.A01(context, 100585);
        f1s.A04 = C273318u.A00(83101);
        f1s.A06 = AbstractC22354AkF.A0A();
        f1s.A09 = AbstractC165607oQ.A0J();
        f1s.A07 = C273318u.A00(82949);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return f1s;
    }
}
