package p000X;

import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.32h */
/* loaded from: classes2.dex */
public abstract class AbstractC671532h extends AbstractC878046y {
    public static final C3I3 A00(Object obj) {
        FbUserSession fbUserSession = (FbUserSession) obj;
        C24750yX.A0G(fbUserSession, 1);
        C3I3 c3i3 = new C3I3();
        c3i3.A00 = fbUserSession;
        c3i3.A01 = C273518x.A00(65648);
        c3i3.A02 = C273518x.A00(16536);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3i3;
    }
}
