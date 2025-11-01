package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* loaded from: classes7.dex */
public final class Gm5 implements HRV {
    public final C273418w A00 = C18N.A0L();
    public final C273418w A01 = ECG.A0K();
    public final C273418w A02 = C273318u.A00(101368);

    public static final long A00(Gm5 gm5) {
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(gm5.A00);
        C28051Cd c28051Cd = C1DM.A08;
        return C2MM.A00(C18O.A06(fbSharedPreferencesA0B, C18P.A1O() ? C1DM.A3O : C1DM.A3I)).A00;
    }

    @Override // p000X.HRV
    public void DJD(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        C28051Cd c28051Cd = C1DM.A08;
        C28051Cd c28051Cd2 = C18P.A1O() ? C1DM.A3O : C1DM.A3I;
        C48c c48cA0A = C273418w.A0A(this.A00);
        c48cA0A.CkB(c28051Cd2, j);
        c48cA0A.commit();
        if (C18N.A1X(C273418w.A09(this.A01), 36322667271834904L)) {
            FbInjector.A00();
            MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 81924);
            GyJ gyJ = GyJ.A00;
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, gyJ);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rA0P, C35681Gye.A00(mailboxFeatureA0Z, mailboxFutureImplA06, 27, j), false);
            ((GQR) C273418w.A0D(this.A02)).A02(fbUserSession, A00(this));
        }
    }
}
