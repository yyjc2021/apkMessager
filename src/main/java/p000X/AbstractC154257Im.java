package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Im */
/* loaded from: classes4.dex */
public abstract class AbstractC154257Im extends AbstractC878046y {
    public static final C124495tZ A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C124495tZ c124495tZ = new C124495tZ();
        c124495tZ.A00 = fbUserSessionA0A;
        c124495tZ.A04 = AbstractC29061Hl.A02(fbUserSessionA0A, 65699);
        c124495tZ.A05 = C273518x.A00(82554);
        c124495tZ.A01 = AbstractC29061Hl.A02(fbUserSessionA0A, 98634);
        c124495tZ.A03 = AbstractC29061Hl.A02(fbUserSessionA0A, 82343);
        c124495tZ.A02 = C273318u.A00(67974);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c124495tZ;
    }
}
