package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPM extends AbstractC878046y {
    public static final C26193CXv A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C26193CXv c26193CXv = new C26193CXv();
        c26193CXv.A00 = fbUserSessionA0A;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c26193CXv;
    }
}
