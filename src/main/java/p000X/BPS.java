package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPS extends AbstractC878046y {
    public static final C7G A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C7G c7g = new C7G();
        ((AbstractC26206CYn) c7g).A00 = fbUserSessionA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c7g.A00 = (C149516xq) AbstractC272018e.A05(68355);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c7g;
    }
}
