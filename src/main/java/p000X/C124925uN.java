package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5uN */
/* loaded from: classes4.dex */
public final class C124925uN {
    public FbUserSession A00;

    public final void A00(String str, int i) {
        AbstractC29061Hl.A06(this.A00, 67461);
        if (C18N.A1X(C1CO.A03(), 72341792024567503L)) {
            str = null;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC22351AkC.A00(168));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A0C();
            C23309B1p c23309B1p = new C23309B1p();
            c23309B1p.A01(C2KN.A0R, "major_surface");
            c23309B1p.A01(C2KO.A0i, "minor_surface");
            c62112rgA0A.A7h(c23309B1p, "surface");
            C23311B1r c23311B1r = new C23311B1r();
            c23311B1r.A01(C2KS.A0p, "type");
            C7DN c7dn = new C7DN();
            c7dn.A06("id", str != null ? C18O.A0c(str) : null);
            c23311B1r.A02(c7dn, "user");
            C7DM c7dm = new C7DM();
            c7dm.A06(C18M.A00(235), C18N.A0l(i));
            c23311B1r.A02(c7dm, "ranking");
            c62112rgA0A.A7h(c23311B1r, "target");
            c62112rgA0A.Beo();
        }
    }
}
