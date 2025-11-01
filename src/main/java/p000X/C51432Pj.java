package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.2Pj */
/* loaded from: classes2.dex */
public final class C51432Pj {
    public final C273418w A01 = C273518x.A00(131091);
    public final C02P A00 = (C02P) C272118f.A01(131141);
    public final C273418w A02 = C273518x.A00(98435);

    public final boolean A00() {
        return ((C34581eE) this.A02.A00.get()).A00();
    }

    public final boolean A01(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        return ((C34581eE) this.A02.A00.get()).A00() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(2378186094022764041L);
    }
}
