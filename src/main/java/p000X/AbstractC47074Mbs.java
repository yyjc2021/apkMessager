package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mbs */
/* loaded from: classes9.dex */
public abstract class AbstractC47074Mbs {
    public static final MOP A00() {
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(AbstractC47483Mis.A00);
        C24750yX.A0G(fbUserSessionA0M, 1);
        MOP mop = new MOP();
        mop.A00 = fbUserSessionA0M;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mop;
    }
}
