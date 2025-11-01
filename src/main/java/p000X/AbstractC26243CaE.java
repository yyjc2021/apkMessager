package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.CaE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26243CaE {
    public static final ThreadKey A00(FbUserSession fbUserSession) {
        AbstractC22356AkH.A1T(fbUserSession, 0);
        Long lA0g = AbstractC18180ln.A0g(C34781ei.A0E(fbUserSession));
        if (lA0g != null) {
            return ThreadKey.A0K(lA0g.longValue(), AbstractC76803hP.A01(fbUserSession));
        }
        return null;
    }
}
