package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.4QE */
/* loaded from: classes3.dex */
public abstract class C4QE extends AbstractC878046y {
    public static final C90104Ii A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C90104Ii c90104Ii = new C90104Ii();
        c90104Ii.A00 = fbUserSession;
        c90104Ii.A02 = C273518x.A00(32876);
        c90104Ii.A01 = AbstractC29061Hl.A02(fbUserSession, 67505);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c90104Ii;
    }
}
