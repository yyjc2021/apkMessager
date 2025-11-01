package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9H5 */
/* loaded from: classes5.dex */
public abstract class C9H5 extends AbstractC878046y {
    public static final C190288xi A00() {
        return new C190288xi();
    }

    public static final C82g A01(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C82g c82g = new C82g();
        c82g.A01 = fbUserSessionA0A;
        c82g.A07 = AbstractC93754aD.A0Q(83191);
        c82g.A09 = AbstractC93754aD.A0Q(66758);
        c82g.A05 = AbstractC93754aD.A0Q(99631);
        c82g.A04 = C273518x.A00(67668);
        c82g.A02 = AbstractC93734aB.A0d();
        c82g.A0A = C273518x.A00(68374);
        c82g.A08 = C273518x.A00(67545);
        c82g.A03 = C273518x.A00(67028);
        c82g.A06 = C273318u.A00(67969);
        c82g.A0D = AnonymousClass001.A0w();
        c82g.A00 = fbUserSessionA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c82g;
    }
}
