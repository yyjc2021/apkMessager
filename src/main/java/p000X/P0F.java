package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P0F extends AbstractC878046y {
    @NeverInline
    public static final C52450Pna A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C52450Pna c52450Pna = new C52450Pna();
        c52450Pna.A00 = fbUserSessionA0A;
        c52450Pna.A01 = C17700kr.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52450Pna;
    }
}
