package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BcU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24233BcU extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public boolean A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        MigColorScheme migColorScheme;
        C2HE c2heA0V;
        C2H9 c2h9A0g;
        C24750yX.A0G(c479229a, 0);
        boolean z = this.A02;
        FbUserSession fbUserSession = this.A00;
        if (z) {
            C272118f.A01(132785);
            C1BN.A09();
            if (!C18N.A1X(C1CO.A08(), 36321868407392666L)) {
                c2h9A0g = null;
                C29Y c29y = C29X.A02;
                C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165627oS.A0F()), 0, AbstractC165627oS.A0B());
                C41681s6 c41681s6 = c479229a.A06;
                return C2H5.A0F(c41681s6, AbstractC22360AkL.A0O(c2h9A0g, c41681s6), c29xA0K);
            }
            c2heA0V = C2H9.A05(c479229a.A06, 0);
            AbstractC165607oQ.A1S(c2heA0V, c479229a, 2132021747);
            c2heA0V.A2V();
            c2heA0V.A2b();
            c2heA0V.A2t(false);
            migColorScheme = this.A01;
        } else {
            EFW efwA0p = AbstractC165627oS.A0p();
            Context contextA00 = AbstractC480329m.A00(c479229a);
            migColorScheme = this.A01;
            AbstractC30254EFd abstractC30254EFdA0h = AbstractC22352AkD.A0h(contextA00, DFJ.A01(fbUserSession, c479229a, this, 22), migColorScheme, efwA0p);
            C41681s6 c41681s62 = c479229a.A06;
            C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
            AbstractC22354AkF.A1A(c0dkA0H, c479229a, 2132021749);
            c2heA0V = AbstractC22363AkO.A0V(c0dkA0H, c41681s62, AbstractC480029j.A08(c479229a, 2132021743), abstractC30254EFdA0h);
            c2heA0V.A2V();
            c2heA0V.A2b();
            c2heA0V.A2t(false);
        }
        c2h9A0g = AbstractC22353AkE.A0g(migColorScheme, c2heA0V);
        C29Y c29y2 = C29X.A02;
        C29X c29xA0K2 = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0s(C0RG.A06, 0, AbstractC165627oS.A0F()), 0, AbstractC165627oS.A0B());
        C41681s6 c41681s63 = c479229a.A06;
        return C2H5.A0F(c41681s63, AbstractC22360AkL.A0O(c2h9A0g, c41681s63), c29xA0K2);
    }
}
