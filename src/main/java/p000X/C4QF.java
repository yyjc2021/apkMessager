package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.4QF */
/* loaded from: classes3.dex */
public abstract class C4QF extends AbstractC878046y {
    public static final C881548t A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C881548t c881548t = new C881548t();
        c881548t.A01 = fbUserSession;
        c881548t.A00 = C18N.A0D();
        c881548t.A03 = AbstractC29061Hl.A02(fbUserSession, 16751);
        c881548t.A04 = C273518x.A00(68528);
        c881548t.A02 = C273518x.A00(32875);
        c881548t.A05 = C273318u.A00(66216);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c881548t;
    }
}
