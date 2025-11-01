package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bcl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24250Bcl extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public C0WF A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C29T c29t;
        C29V c29v;
        C24750yX.A0G(c479229a, 0);
        C23962BSz c23962BSz = (C23962BSz) AbstractC51082Nu.A00(c479229a, this.A02);
        long jA0F = AbstractC165627oS.A0F();
        C28u c28u = C28u.CENTER;
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA0L = AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA06), 0, AbstractC165627oS.A0B());
        C2H6 c2h6A0f = AbstractC22352AkD.A0f(jA0F);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        String str = c23962BSz.A00;
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2HE c2heA05 = C2H9.A05(c41681s62, 0);
        if (str == null) {
            AbstractC165607oQ.A1S(c2heA05, c2h4A0V, 2132021193);
            c29t = C29T.A04;
            c2heA05.A2W();
            c29v = C29V.A0B;
        } else {
            c2heA05.A2q(AbstractC480029j.A09(c2h4A0V, String.valueOf(str), 2132033476));
            c29t = C29T.A04;
            c2heA05.A2W();
            c29v = C29V.A09;
        }
        c2heA05.A2n(c29v);
        MigColorScheme migColorScheme = this.A01;
        c2heA05.A2p(migColorScheme);
        c2heA05.A2M(false);
        C2HE c2heA0e = AbstractC22360AkL.A0e(c41681s62, c2h4A0V, c2heA05, 0);
        AbstractC165607oQ.A1S(c2heA0e, c2h4A0V, 2132033470);
        c2heA0e.A2o(c29t);
        c2heA0e.A2V();
        c2heA0e.A2p(migColorScheme);
        c2heA0e.A2M(false);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        return C2H5.A0H(c41681s6, c2h4A0V, c29xA0L, c2h6A0f, null, c28u, null, null, false);
    }
}
