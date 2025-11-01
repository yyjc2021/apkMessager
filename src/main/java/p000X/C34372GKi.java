package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.GKi */
/* loaded from: classes7.dex */
public final class C34372GKi {
    public final C273418w A01 = C18N.A0L();
    public final C273418w A00 = C273518x.A00(67365);

    public static FbSharedPreferences A00(F4M f4m) {
        C40311pR c40311pR = f4m.A01;
        C24750yX.A0F(c40311pR);
        return (FbSharedPreferences) ((C34372GKi) c40311pR.A0E.A00.get()).A01.A00.get();
    }

    public final void A01(FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(fbUserSession, 0);
        C18N.A1I(C273418w.A0A(this.A01), C1DM.A38, z);
        MailboxFeature mailboxFeatureA0Z = AbstractC22355AkG.A0Z(fbUserSession, 81924);
        GyF gyF = GyF.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeatureA0Z, 0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, gyF);
        if (interfaceExecutorC879147rA0P.CtE(new C35639Gwo(3, mailboxFutureImplA06, mailboxFeatureA0Z, z))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }

    public final boolean A02(FbUserSession fbUserSession) {
        return ((C34331dm) C273418w.A0D(this.A00)).A03(fbUserSession, 66) && C18N.A1X(C1CO.A08(), 36321726673537095L);
    }
}
