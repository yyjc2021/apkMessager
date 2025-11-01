package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Iw */
/* loaded from: classes4.dex */
public abstract class AbstractC154357Iw extends AbstractC878046y {
    public static final C123605ro A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C123605ro c123605ro = new C123605ro();
        c123605ro.A01 = fbUserSession;
        c123605ro.A02 = AbstractC29061Hl.A02(fbUserSession, 67209);
        AbstractC29061Hl.A02(fbUserSession, 65744);
        C273318u.A01(C18N.A0D(), 65763);
        c123605ro.A00 = new C0SN(0);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c123605ro;
    }
}
