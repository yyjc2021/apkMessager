package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J2 */
/* loaded from: classes4.dex */
public abstract class C7J2 extends AbstractC878046y {
    public static final C122545pm A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C122545pm c122545pm = new C122545pm();
        c122545pm.A00 = fbUserSessionA0A;
        c122545pm.A02 = C18N.A0L();
        c122545pm.A01 = C273318u.A00(82248);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c122545pm;
    }
}
