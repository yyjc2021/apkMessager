package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.ELd */
/* loaded from: classes7.dex */
public final class C30394ELd {
    public static final void A00(EnumC81693qi enumC81693qi, FbUserSession fbUserSession, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(97));
        if (c62112rgA0A.isSampled()) {
            C127065yn c127065yn = new C127065yn();
            ECF.A1M(C2KN.A0C, c127065yn);
            c127065yn.A01(C2KO.A0P, "minor_surface");
            C127075yo c127075yo = new C127075yo();
            AbstractC22358AkJ.A16(c127075yo, j);
            ESO eso = new ESO();
            AbstractC22352AkD.A1A(enumC81693qi, eso);
            C127085yp c127085yp = new C127085yp();
            c127085yp.A02(c127075yo, "community");
            AbstractC22363AkO.A1A(c127085yp, eso, c127065yn, c62112rgA0A, "button");
        }
    }
}
