package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GEa {
    public static C32926FfB A00(Context context, FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 3);
        C32926FfB c32926FfB = new C32926FfB();
        c32926FfB.A00 = j;
        c32926FfB.A04 = AbstractC29061Hl.A00(context, fbUserSession, 66145);
        c32926FfB.A03 = AbstractC29061Hl.A00(context, fbUserSession, 65699);
        c32926FfB.A02 = AbstractC22354AkF.A0F();
        c32926FfB.A01 = AbstractC22352AkD.A0A();
        C30260EFn c30260EFn = new C30260EFn(c32926FfB, 1);
        c32926FfB.A05 = c30260EFn;
        ECH.A0k(c32926FfB.A04).A00(c30260EFn);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32926FfB;
    }
}
