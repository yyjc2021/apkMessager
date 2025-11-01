package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7Iz */
/* loaded from: classes4.dex */
public abstract class AbstractC154387Iz extends AbstractC878046y {
    public static final C124165sx A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C124165sx c124165sx = new C124165sx();
        c124165sx.A00 = fbUserSessionA0A;
        c124165sx.A03 = C273318u.A00(99136);
        c124165sx.A02 = AbstractC93734aB.A0W();
        c124165sx.A04 = new C124175sy(c124165sx);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c124165sx;
    }
}
