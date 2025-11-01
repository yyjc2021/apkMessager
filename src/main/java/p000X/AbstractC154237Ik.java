package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ik */
/* loaded from: classes4.dex */
public abstract class AbstractC154237Ik extends AbstractC878046y {
    public static final C124135su A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C124135su c124135su = new C124135su();
        c124135su.A00 = fbUserSessionA0A;
        c124135su.A04 = C273318u.A00(99139);
        c124135su.A02 = AbstractC93734aB.A0W();
        c124135su.A03 = C273318u.A00(68673);
        c124135su.A05 = new C124145sv(c124135su);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c124135su;
    }
}
