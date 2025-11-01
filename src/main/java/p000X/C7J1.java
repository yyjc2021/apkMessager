package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J1 */
/* loaded from: classes4.dex */
public abstract class C7J1 extends AbstractC878046y {
    public static final C138256dh A00(Object obj) {
        FbUserSession fbUserSessionA0A = AbstractC93764aE.A0A(obj);
        C138256dh c138256dh = new C138256dh();
        c138256dh.A00 = fbUserSessionA0A;
        c138256dh.A01 = C273518x.A00(16406);
        c138256dh.A02 = C273518x.A00(67578);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c138256dh;
    }
}
