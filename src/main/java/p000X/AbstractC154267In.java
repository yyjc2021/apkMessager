package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7In */
/* loaded from: classes4.dex */
public abstract class AbstractC154267In extends AbstractC878046y {
    public static final C95204d1 A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C95204d1 c95204d1 = new C95204d1();
        c95204d1.A00 = fbUserSessionA0A;
        c95204d1.A01 = AbstractC93734aB.A0Y();
        c95204d1.A04 = C273318u.A00(69504);
        c95204d1.A03 = C273318u.A00(69503);
        c95204d1.A02 = AbstractC29061Hl.A02(fbUserSessionA0A, 69500);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c95204d1;
    }
}
