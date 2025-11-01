package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Be7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24334Be7 extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public C28062DKh A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(82451);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_START;
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29xA0S = AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1);
        long jA08 = AbstractC22359AkK.A08(EnumC45451zD.A06);
        C29X c29xA00 = AbstractC22362AkN.A0M(AbstractC22362AkN.A0W(c29xA0S, AbstractC165607oQ.A0r(0, jA08), 0, AbstractC165617oR.A06()), 48.0d, 0).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
        c2heA0p.A2p(this.A03);
        AbstractC22358AkJ.A1S(c2heA0p, this.A02.A00);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0p);
        return C2H5.A0l(c41681s6, c2h4A0V, c29xA00, c28u, enumC49622Gn);
    }
}
