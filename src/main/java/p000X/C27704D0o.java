package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.D0o */
/* loaded from: classes6.dex */
public final class C27704D0o {
    public static final Long A00(FbUserSession fbUserSession) {
        FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
        String str = fbUserSessionImpl.A00;
        if (fbUserSessionImpl.A04) {
            return null;
        }
        return C18O.A0c(str);
    }
}
