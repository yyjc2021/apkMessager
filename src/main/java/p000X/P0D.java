package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class P0D extends AbstractC878046y {
    @NeverInline
    public static final C52749Psk A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C52749Psk c52749Psk = new C52749Psk();
        c52749Psk.A00 = fbUserSessionA0A;
        c52749Psk.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52749Psk;
    }
}
