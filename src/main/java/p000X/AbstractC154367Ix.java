package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Ix */
/* loaded from: classes4.dex */
public abstract class AbstractC154367Ix extends AbstractC878046y {
    public static final C65T A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C65T c65t = new C65T();
        c65t.A00 = fbUserSessionA0A;
        c65t.A04 = new AtomicReference(null);
        c65t.A01 = AbstractC93734aB.A0W();
        c65t.A03 = AbstractC93744aC.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c65t;
    }
}
