package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Cyj */
/* loaded from: classes6.dex */
public final class C27618Cyj {
    public final C273418w A00 = C273518x.A00(99467);

    public final boolean A00(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        if (!A02(fbUserSession, j)) {
            return false;
        }
        C0M4 c0m4 = this.A00.A00;
        return AbstractC22360AkL.A0g(c0m4, j).Ac4(108367866033799169L) || AbstractC22360AkL.A0g(c0m4, j).Ac4(108367883213471756L);
    }

    public final boolean A01(FbUserSession fbUserSession, long j) {
        C24750yX.A0G(fbUserSession, 0);
        if (!A00(fbUserSession, j)) {
            return false;
        }
        C0M4 c0m4 = this.A00.A00;
        return (AbstractC22360AkL.A0g(c0m4, j).Ac4(108367866033864706L) || AbstractC22360AkL.A0g(c0m4, j).Ac4(108367883213537293L)) ? false : true;
    }

    public final boolean A02(FbUserSession fbUserSession, long j) {
        if (!C18N.A1X(C1CO.A0B(fbUserSession, 0), 36320489722888625L)) {
            return false;
        }
        C0M4 c0m4 = this.A00.A00;
        return AbstractC22360AkL.A0g(c0m4, j).Ac4(108367866033602560L) || AbstractC22360AkL.A0g(c0m4, j).Ac4(108367883213471756L);
    }
}
