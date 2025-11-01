package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* loaded from: classes8.dex */
public abstract class JGS {
    public static void A00(Bundle bundle, AnonymousClass473 anonymousClass473) {
        FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
        C24750yX.A0G(fbUserSession, 0);
        bundle.putString(C18M.A00(1285), ((FbUserSessionImpl) fbUserSession).A02);
    }
}
