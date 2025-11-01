package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J4 */
/* loaded from: classes4.dex */
public abstract class C7J4 extends AbstractC878046y {
    public static final C122635pv A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C122635pv c122635pv = new C122635pv();
        c122635pv.A00 = fbUserSessionA0A;
        c122635pv.A01 = C18N.A0L();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c122635pv;
    }
}
