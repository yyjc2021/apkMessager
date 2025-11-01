package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.2e5 */
/* loaded from: classes2.dex */
public final class C55582e5 {
    public C1SW A00 = new C1SW(null);

    public void A00(FbUserSession fbUserSession, String str) {
        C02M.A05("NavigationLoggerTapCore.setLastNavigationTapPoint", 2004585525);
        try {
            this.A00 = new C1SW(str);
            if ("foreground".equals(str)) {
                C55592e6 c55592e6 = (C55592e6) C1C7.A04(fbUserSession, 65831);
                synchronized (c55592e6) {
                    C02M.A05("AttributionIdV2ManagerImpl.updateAttributionScopeStateOnForeground", 24924767);
                    try {
                        c55592e6.A02 = null;
                        C55592e6.A05(c55592e6, "foreground");
                        C02M.A00(1282688116);
                    } catch (Throwable th) {
                        C02M.A00(-1163876083);
                        throw th;
                    }
                }
            }
            C02M.A00(-2031559889);
        } catch (Throwable th2) {
            C02M.A00(1764286890);
            throw th2;
        }
    }
}
