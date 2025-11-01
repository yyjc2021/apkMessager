package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.82Y */
/* loaded from: classes5.dex */
public final class C82Y {
    public final C273418w A00 = C273518x.A00(65663);
    public final C273418w A01 = C273318u.A00(67130);

    public final void A00() {
        C28051Cd c28051Cd = C1DM.A53;
        C0M4 c0m4 = this.A00.A00;
        C18O.A1H(C18P.A0U(c0m4), c28051Cd, C18N.A0R(c0m4).Atr(c28051Cd, 0));
    }

    public final void A01() {
        C18N.A1I(C273418w.A0A(this.A00), C1DM.A4f, false);
    }

    public final boolean A02(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        C0M4 c0m4 = this.A01.A00;
        if (C18N.A1X(C1CO.A09(c0m4), 36312595573577050L)) {
            C0M4 c0m42 = this.A00.A00;
            if (C18N.A0R(c0m42).Ac7(C1DM.A4f, true) && C18N.A0R(c0m42).Atr(C1DM.A53, 0) < C18N.A08(C1CO.A09(c0m4), 36594070550743009L)) {
                return true;
            }
        }
        return false;
    }
}
