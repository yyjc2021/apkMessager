package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inbox.units.StaticUnitConfig;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.1gb */
/* loaded from: classes2.dex */
public abstract class AbstractC35781gb {
    public static final C35751gX A00(FbUserSession fbUserSession) {
        C35801gd c35801gd;
        AbstractC272018e.A05(68418);
        StaticUnitConfig staticUnitConfig = C35751gX.A09;
        if (C35791gc.A04(fbUserSession)) {
            C24750yX.A0G(staticUnitConfig, 1);
            c35801gd = new C35801gd(fbUserSession, staticUnitConfig, null, null);
        } else {
            c35801gd = null;
        }
        return new C35751gX(staticUnitConfig, null, c35801gd, null, HeterogeneousMap.A02, null, null, null, false);
    }
}
