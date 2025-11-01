package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.4ph */
/* loaded from: classes4.dex */
public final class C102084ph {
    public long A01;
    public final C273418w A04 = AbstractC93734aB.A0d();
    public final C273418w A03 = C273518x.A00(68670);
    public final C273418w A02 = C273518x.A00(67752);
    public int A00 = -1;

    public final void A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A02.A00;
        FbSharedPreferences fbSharedPreferencesA00 = C41371rR.A00((C41371rR) c0m4.get());
        C28051Cd c28051Cd = AbstractC41381rS.A00;
        if (fbSharedPreferencesA00.BRj(c28051Cd)) {
            this.A03.A00.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36311998572597643L)) {
                this.A01 = C273418w.A00(this.A04);
                C41371rR c41371rR = (C41371rR) c0m4.get();
                int iAtr = C41371rR.A00(c41371rR).Atr(c28051Cd, -1);
                C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A02, -1);
                C41371rR.A00(c41371rR).Atr(AbstractC41381rS.A01, -1);
                this.A00 = iAtr;
            }
        }
    }
}
