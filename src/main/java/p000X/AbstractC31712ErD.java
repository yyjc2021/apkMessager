package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.ErD */
/* loaded from: classes7.dex */
public abstract class AbstractC31712ErD extends AbstractC878046y {
    public static final C1080155h A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C28051Cd c28051Cd = C1080155h.A02;
        C24750yX.A0G(fbUserSession, 1);
        C1080155h c1080155h = new C1080155h();
        c1080155h.A00 = fbUserSession;
        c1080155h.A01 = C18N.A0L();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c1080155h;
    }
}
