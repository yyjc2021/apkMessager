package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.3qT */
/* loaded from: classes3.dex */
public final class C81553qT {
    public final C273418w A02 = C273518x.A00(131142);
    public final C02P A00 = (C02P) C272118f.A01(131141);
    public final C273418w A01 = C273518x.A00(67365);

    public boolean A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        if (!((Boolean) this.A02.A00.get()).booleanValue() && this.A00 == C02P.A0Q && ((C34331dm) this.A01.A00.get()).A03(fbUserSession, 12) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378185892159300835L) && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378185892159497446L)) {
            return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378185892159366372L);
        }
        return false;
    }
}
